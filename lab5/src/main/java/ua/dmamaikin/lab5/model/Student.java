package ua.dmamaikin.lab5.model;

import java.time.LocalDate;

/** Студент — рядок таблиці student. */
public record Student(int id,
                      String surname,
                      String name,
                      String patronymic,
                      LocalDate birthday,
                      String recordBook) {

    public String fullName() {
        return surname + " " + name + " " + patronymic;
    }
}
