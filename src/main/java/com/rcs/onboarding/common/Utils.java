package com.rcs.onboarding.common;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class Utils {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final Logger log = LoggerFactory.getLogger(Utils.class);

    private Utils() {}

    public static String serializeToJson(Map<String, Object> formData) {
        try {
            if (formData == null) return "{}";
            return objectMapper.writeValueAsString(formData);
        } catch (JsonProcessingException e) {
            log.error("Error serializing form data to JSON", e);
            throw new RuntimeException("Failed to process form data structure");
        }
    }

    public static Map<String, Object> deserializeFromJson(String json) {
        try {
            if (json == null || json.isEmpty()) return Map.of();
            return objectMapper.readValue(json, Map.class);
        } catch (JsonProcessingException e) {
            log.error("Error deserializing JSON to Map", e);
            return Map.of();
        }
    }
}