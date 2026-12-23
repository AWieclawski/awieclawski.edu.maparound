package edu.awieclawski.maparound.util;

import edu.awieclawski.maparound.dto.*;

import java.util.Map;

public class MockedObjectsUtility {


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

    public static CarDTO getMockedCarDTO() {
        CarDTO ud = new CarDTO(100L, "Fiat");
        FuelType ut = FuelType.BIO_DIESEL;
        return new CarDTO(ud, ut);
    }

    public static String userDataObjectAsString() {
        return getMockedUserData().toString();
    }

    public static String fakeUserTypeObjectAsString() {
        return "{\"userData\":{\"id\":100,\"firstName\":\"Ranjani\",\"lastName\":\"Harish\",\"city\":\"Sydney\",\"createdDate\":\"15/12/2026\"},\"userType\":\"99\"}";
    }

    public static String fakeCarObjectAsString() {
        return "{\"id\":100,\"name\":\"Fiat\",\"fuelType\":\"FAKE_FUEL\"}";
    }
}
