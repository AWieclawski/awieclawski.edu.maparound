package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum FuelType {
    ELECTRIC, BIO_DIESEL;

    private static final String ERR_MESSAGE = "Value: %s does not exist in [%s] enum";

    public static String getErrorMessage(String variable) {
        return String.format(ERR_MESSAGE, variable, FuelType.class.getSimpleName());
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FuelType fromId(String name) {
        System.out.println("Entered creator method: " + name);
        for (FuelType type : FuelType.values()) {
            if (type.name().equals(name)) {
                return type;
            }
        }

        throw new IllegalArgumentException(getErrorMessage(name));
    }

}
