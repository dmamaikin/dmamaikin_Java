package ua.dmamaikin.university.storage;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import ua.dmamaikin.university.model.University;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Запис університету у формат JSON, збереження у файл, читання з файлу
 * та відновлення об'єкта з тексту JSON. Використовує бібліотеку Jackson.
 */
public class JsonManager {

    private final ObjectMapper mapper;

    public JsonManager() {
        mapper = new ObjectMapper()
                // працюємо напряму з полями класів, а не з гетерами/сетерами
                .setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
                .setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY)
                .setVisibility(PropertyAccessor.CREATOR, JsonAutoDetect.Visibility.ANY)
                .enable(SerializationFeature.INDENT_OUTPUT);
    }

    /** Перетворює університет на текст у форматі JSON. */
    public String toJson(University university) throws JsonProcessingException {
        return mapper.writeValueAsString(university);
    }

    /** Відновлює університет з тексту у форматі JSON. */
    public University fromJson(String json) throws JsonProcessingException {
        return mapper.readValue(json, University.class);
    }

    /** Записує університет у файл у форматі JSON. */
    public void writeToFile(University university, Path file) throws IOException {
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(file, toJson(university), StandardCharsets.UTF_8);
    }

    /** Зчитує файл у форматі JSON і створює з нього об'єкт університету. */
    public University readFromFile(Path file) throws IOException {
        return fromJson(Files.readString(file, StandardCharsets.UTF_8));
    }
}
