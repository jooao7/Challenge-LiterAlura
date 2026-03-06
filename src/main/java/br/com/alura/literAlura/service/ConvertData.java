package br.com.alura.literAlura.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertData implements IConvertData {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T getData(String json, Class<T> tClass) {
        if (json == null || json.isBlank()) {
            throw new IllegalArgumentException("JSON input is null or empty");
        }
        try {
            return mapper.readValue(json, tClass);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error parsing JSON to " + tClass.getSimpleName(), e);
        }
    }
}