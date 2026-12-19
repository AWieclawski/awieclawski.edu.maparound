package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import edu.awieclawski.maparound.mapper.JsonMapperUtility;
import edu.awieclawski.maparound.util.MockedUsersUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserTypeDTOTest {

    @Test
    public void deserializeImmutableObjects() throws JsonProcessingException {
        String userTypeData = JsonMapperUtility.TIME_MODULE_MAPPER.writeValueAsString(MockedUsersUtility.getMockedUserTypeData());
        System.out.println("USER_TYPE: " + userTypeData);
        UserTypeDTO user = JsonMapperUtility.TIME_MODULE_MAPPER.readValue(userTypeData, UserTypeDTO.class);
        assertNotNull(user);
    }

    @Test
    public void serializeFakeImmutableObjects() throws JsonProcessingException {
        String userTypeData = MockedUsersUtility.fakeUserTypeObjectAsString();
        System.out.println("FAKE_USER_TYPE: " + userTypeData);
        JsonNode jsonNode = JsonMapperUtility.TIME_MODULE_MAPPER.readTree(userTypeData);
        String errMessage = UserType.getErrorMessage(userTypeData);
        System.out.println("ERR_MESSAGE: " + errMessage);
        assertThrows(IllegalArgumentException.class, () -> JsonMapperUtility.map(jsonNode, UserTypeDTO.class), errMessage);
    }

}