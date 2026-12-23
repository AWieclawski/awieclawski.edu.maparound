package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import edu.awieclawski.maparound.exceptions.DeserializeException;
import edu.awieclawski.maparound.mapper.JsonMapperUtility;
import edu.awieclawski.maparound.util.MockedObjectsUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserTypeDTOTest {

    @Test
    public void deserializeImmutableObjects() throws JsonProcessingException {
        String userTypeData = JsonMapperUtility.TIME_MODULE_MAPPER.writeValueAsString(MockedObjectsUtility.getMockedUserTypeData());
        UserTypeDTO user = JsonMapperUtility.TIME_MODULE_MAPPER.readValue(userTypeData, UserTypeDTO.class);
        assertNotNull(user);
    }

    @Test
    public void serializeFakeUserTypeDTOJson_with_fakeUserTypeIdNumber() throws JsonProcessingException {
        String userTypeData = MockedObjectsUtility.fakeUserTypeObjectAsString();
        JsonNode jsonNode = JsonMapperUtility.TIME_MODULE_MAPPER.readTree(userTypeData);
        Throwable ex = null;
        try {
            JsonMapperUtility.map(jsonNode, UserTypeDTO.class);
        } catch (RuntimeException e) {
            ex = e;
        }
        assertNotNull(ex);
        assertTrue(ex.getMessage().contains(UserType.class.getSimpleName()));
        assertTrue(ex.getClass().getSimpleName().contains(DeserializeException.class.getSimpleName()));
    }

}