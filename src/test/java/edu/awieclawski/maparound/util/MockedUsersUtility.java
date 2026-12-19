package edu.awieclawski.maparound.util;

import edu.awieclawski.maparound.dto.UserDTO;
import edu.awieclawski.maparound.dto.UserType;
import edu.awieclawski.maparound.dto.UserTypeDTO;

import java.util.Map;

public class MockedUsersUtility {


    public static UserDTO getMockedUserData() {
        return new UserDTO(100L, "Ranjani", "Harish", "Sydney");
    }

    public static Map<String, String> getMockedUserDataMap() {
        return Map.of("id", "100", "firstName","Ranjani", "lastName","Harish", "city","Sydney");
    }

    public static UserTypeDTO getMockedUserTypeData() {
        UserDTO ud = new UserDTO(100L, "Ranjani", "Harish", "Sydney");
        UserType ut = UserType.EXTERNAL;
        return new UserTypeDTO(ud, ut);
    }

    public static String userDataObjectAsString() {
        return getMockedUserData().toString();
    }

    public static String fakeUserTypeObjectAsString() {
        return "{\"userData\":{\"id\":100,\"firstName\":\"Ranjani\",\"lastName\":\"Harish\",\"city\":\"Sydney\",\"createdDate\":\"15/12/2026\"},\"userType\":\"99\"}";
    }

}
