package ua.dmamaikin.lab5.repository;

import ua.dmamaikin.lab5.model.Student;

import java.time.Month;
import java.util.List;

/** Доступ до даних про студентів. */
public interface StudentRepository {

    /** Студенти, які народилися у вказаному місяці (будь-якого року). */
    List<Student> findByBirthMonth(Month month);

    /** Загальна кількість студентів у таблиці. */
    int count();
}
