package com.summerpractice.data;

import com.summerpractice.annotations.JsonSource;
import org.testng.annotations.DataProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
public class JsonDataProvider {
    @DataProvider(name = "jsonData")
    public Object[][] getJsonData(Method method) throws IOException {
        JsonSource source = method.getAnnotation(JsonSource.class);
        if (source == null) {
            throw new IllegalArgumentException("Test method must have @JsonSource annotation");
        }
        ObjectMapper mapper = new ObjectMapper();
        Object[] items = (Object[]) mapper.readValue(
                new File("src/test/resources/" + source.file()),
                mapper.getTypeFactory().constructArrayType(source.type())
        );
        for (Object item : items) {
            try {
                String id = (String) item.getClass().getMethod("getId").invoke(item);
                if (id.equalsIgnoreCase(source.id())) {
                    return new Object[][] { { item } }; // return whole POJO
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to read ID field from object", e);
            }
        }
        throw new IllegalArgumentException("No entry found with id: " + source.id());
    }
}