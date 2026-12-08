
package com.api.automation.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtils {

    private static final ObjectMapper mapper = new ObjectMapper();

    // Java Object to JSON String
    public static String convertToJson(Object object) {

        try {
            return mapper.writeValueAsString(object);

        } catch (IOException e) {
            throw new RuntimeException("JSON Serialization failed", e);
        }
    }

    // JSON String to Java Object
    public static <T> T convertFromJson(String json, Class<T> classType) {

        try {
            return mapper.readValue(json, classType);

        } catch (IOException e) {
            throw new RuntimeException("JSON Deserialization failed", e);
        }
    }

    // Read JSON from File
    public static <T> T readJsonFile(String filePath, Class<T> classType) {

        try {
            return mapper.readValue(new File(filePath), classType);

        } catch (IOException e) {
            throw new RuntimeException("Unable to read JSON file", e);
        }
    }
}
