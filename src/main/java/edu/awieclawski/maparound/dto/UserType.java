package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum UserType {

    EXTERNAL("100"),
    INTERNAL("101");

    private static final String ERR_MESSAGE = "Value with id = %s does not exist in [%s] enum";

    public static String getErrorMessage(String variable) {
        return String.format(ERR_MESSAGE, variable, UserType.class.getSimpleName());
    }

    private final String id;

    UserType(String id) {
        this.id = id;
    }

    @JsonValue
    public String getId() {
        return this.id;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UserType fromId(String id) {
        System.out.println("Entered creator method: " + id);
        for (UserType type : UserType.values()) {
            if (type.getId().equals(id)) {
                return type;
            }
        }

        throw new IllegalArgumentException(getErrorMessage(id));
    }
}
