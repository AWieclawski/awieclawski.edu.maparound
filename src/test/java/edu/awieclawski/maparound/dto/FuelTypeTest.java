package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import edu.awieclawski.maparound.exceptions.DeserializeException;
import edu.awieclawski.maparound.mapper.JsonMapperUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FuelTypeTest {

    @Test
    public void deserializeImmutableObjects() throws JsonProcessingException {
        String fuelType =  JsonMapperUtility.SIMPLE_MAPPER.writeValueAsString(FuelType.BIO_DIESEL);
        FuelType user = JsonMapperUtility.SIMPLE_MAPPER.readValue(fuelType, FuelType.class);
        assertNotNull(user);
    }

    @Test
    public void deserializeFakeObjects() throws JsonProcessingException {
        String fuelType = "\"FAKE\"";
        JsonNode jsonNode = JsonMapperUtility.SIMPLE_MAPPER.readTree(fuelType);
        Throwable ex = null;
        try {
            JsonMapperUtility.map(jsonNode, FuelType.class);
        } catch (RuntimeException e) {
            ex = e;
        }
        assertNotNull(ex);
        assertTrue(ex.getMessage().contains(FuelType.class.getSimpleName()));
        assertTrue(ex.getClass().getSimpleName().contains(DeserializeException.class.getSimpleName()));
    }

}