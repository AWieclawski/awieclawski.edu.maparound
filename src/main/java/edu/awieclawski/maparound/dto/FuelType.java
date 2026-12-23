package edu.awieclawski.maparound.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import edu.awieclawski.maparound.exceptions.JsonValueException;

public enum FuelType {
    ELECTRIC, BIO_DIESEL;

    private static final String ERR_MESSAGE = "Value: %s does not exist in [%s] enum";

    private static String getErrorMessage(String variable) {
        return String.format(ERR_MESSAGE, variable, FuelType.class.getSimpleName());
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FuelType fromName(String name) {
        for (FuelType type : FuelType.values()) {
            if (type.name().equals(name)) {
                return type;
            }
        }
        String errMessage = FuelType.getErrorMessage(name);
        throw new JsonValueException(errMessage);
    }
}
