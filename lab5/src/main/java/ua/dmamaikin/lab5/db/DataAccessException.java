package ua.dmamaikin.lab5.db;

/** Неперевірюваний виняток, що обгортає помилки роботи з базою даних. */
public class DataAccessException extends RuntimeException {

    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
