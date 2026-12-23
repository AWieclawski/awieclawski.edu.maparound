package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import edu.awieclawski.maparound.exceptions.DeserializeException;
import edu.awieclawski.maparound.mapper.JsonMapperUtility;
import edu.awieclawski.maparound.util.MockedObjectsUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CarDTOTest {

    @Test
    public void deserializeImmutableObjects() throws JsonProcessingException {
        String carJson = JsonMapperUtility.SIMPLE_MAPPER.writeValueAsString(MockedObjectsUtility.getMockedCarDTO());
        CarDTO carDTO = JsonMapperUtility.SIMPLE_MAPPER.readValue(carJson, CarDTO.class);
        assertNotNull(carDTO);
    }

    @Test
    public void deserializeFakeCarDTOJson_with_FakeFuelType() throws JsonProcessingException {
        String carJson = MockedObjectsUtility.fakeCarObjectAsString();
        JsonNode jsonNode = JsonMapperUtility.SIMPLE_MAPPER.readTree(carJson);
        Throwable ex = null;
        try {
            JsonMapperUtility.map(jsonNode, CarDTO.class);
        } catch (RuntimeException e) {
            ex = e;
        }
        assertNotNull(ex);
        assertTrue(ex.getMessage().contains(FuelType.class.getSimpleName()));
        assertTrue(ex.getClass().getSimpleName().contains(DeserializeException.class.getSimpleName()));
    }

}