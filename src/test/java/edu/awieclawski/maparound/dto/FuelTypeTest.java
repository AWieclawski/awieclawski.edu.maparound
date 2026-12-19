package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import edu.awieclawski.maparound.mapper.JsonMapperUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FuelTypeTest {

    @Test
    public void deserializeImmutableObjects() throws JsonProcessingException {
        String fuelType = "\"BIO_DIESEL\"";
        System.out.println("FUEL_TYPE: " + fuelType);
        FuelType user = JsonMapperUtility.SIMPLE_MAPPER.readValue(fuelType, FuelType.class);
        assertNotNull(user);
    }

    @Test
    public void deserializeFakeObjects() throws JsonProcessingException {
        String fuelType = "\"FAKE\"";
        System.out.println("FAKE_FUEL_TYPE: " + fuelType);
        JsonNode jsonNode = JsonMapperUtility.SIMPLE_MAPPER.readTree(fuelType);
        String errMessage = FuelType.getErrorMessage(fuelType);
        System.out.println("ERR_MESSAGE: " + errMessage);
        assertThrows(IllegalArgumentException.class, () -> JsonMapperUtility.map(jsonNode, FuelType.class), errMessage);
    }

}