package edu.awieclawski.maparound.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class JsonMapperUtility {

    public static final ObjectMapper TIME_MODULE_MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public static final ObjectMapper SIMPLE_MAPPER = new ObjectMapper();

    public static  <T> T map(JsonNode form, Class<T> clazz) {
        try {
            return TIME_MODULE_MAPPER.treeToValue(form, clazz);
        } catch (JsonProcessingException e) {
            throw new org.springframework.boot.json.JsonParseException(e);
        }
    }
}
