package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import edu.awieclawski.maparound.mapper.JsonMapperUtility;
import edu.awieclawski.maparound.util.MockedUsersUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * https://reflectoring.io/spring-jsoncreator/
 */
class UserDTOTest {

    @Test
    public void deserializeImmutableObjects() throws JsonProcessingException {
        String userData = JsonMapperUtility.TIME_MODULE_MAPPER.writeValueAsString(MockedUsersUtility.getMockedUserData());
        System.out.println("USER: " + userData);
        UserDTO user = JsonMapperUtility.TIME_MODULE_MAPPER.readValue(userData, UserDTO.class);
        assertNotNull(user);
    }

}