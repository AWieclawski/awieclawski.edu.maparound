package edu.awieclawski.maparound.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import edu.awieclawski.maparound.exceptions.DeserializeException;
import edu.awieclawski.maparound.exceptions.JsonValueException;

import java.util.Objects;

public class JsonMapperUtility {

    public static final ObjectMapper TIME_MODULE_MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public static final ObjectMapper SIMPLE_MAPPER = new ObjectMapper();

    public static  <T> T map(JsonNode form, Class<T> clazz) {
        try {
            return TIME_MODULE_MAPPER.treeToValue(form, clazz);
        } catch (JsonProcessingException e) {
            Throwable causeUsingByName = findCauseUsingByName(e, JsonValueException.class.getSimpleName());
            throw new DeserializeException(causeUsingByName.getMessage(), causeUsingByName);
        }
    }

    public static Throwable findCauseUsingByName(Throwable throwable, String name) {
        Objects.requireNonNull(throwable);
        Throwable rootCause = throwable;
        while (!rootCause.getClass().getSimpleName().contains(name)) {
            if (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
                rootCause = rootCause.getCause();
            }
        }
        System.out.println("ROOT_CAUSE: " + rootCause.getMessage() + rootCause.getClass().getSimpleName());
        return rootCause;
    }
}
