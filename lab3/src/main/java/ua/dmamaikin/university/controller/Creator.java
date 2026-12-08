package ua.dmamaikin.university.controller;

/**
 * Загальний інтерфейс створювача підрозділу за назвою.
 *
 * @param <T> тип підрозділу, який створюється
 */
public interface Creator<T> {

    T create(String name);
}
