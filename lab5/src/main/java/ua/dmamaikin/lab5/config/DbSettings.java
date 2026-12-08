package ua.dmamaikin.lab5.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Параметри підключення до бази даних, які зчитуються з файлу db.properties. */
public record DbSettings(String url, String user, String password) {

    private static final String RESOURCE = "/db.properties";

    public static DbSettings load() {
        Properties properties = new Properties();
        try (InputStream in = DbSettings.class.getResourceAsStream(RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException("Не знайдено файл ресурсів " + RESOURCE);
            }
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Не вдалося прочитати " + RESOURCE, e);
        }
        return new DbSettings(
                required(properties, "db.url"),
                required(properties, "db.user"),
                properties.getProperty("db.password", ""));
    }

    private static String required(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("У db.properties не задано параметр " + key);
        }
        return value.trim();
    }
}
