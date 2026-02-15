package org.example.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonUtils {
    public ObjectMapper objectMapper;

    public JsonUtils() {
        this.objectMapper = new ObjectMapper();
    }

    public <T> void guardarEnJson(String path, List<T> lista){
        try {
            objectMapper.writeValue(new File(path),lista);
        } catch (IOException e) {
            System.out.println("Error al insertar en el archivo json");
        }
    }
}
