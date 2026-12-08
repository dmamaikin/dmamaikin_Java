package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Sex;
import ua.dmamaikin.university.model.Student;

/**
 * Створює студентів. Для генерації ПІБ використовує нижчий за рівнем {@link HumanCreator},
 * а номер залікової книжки видає послідовно.
 */
public class StudentCreator {

    private final HumanCreator humanCreator;
    private final String recordBookPrefix;
    private int nextNumber = 1;

    public StudentCreator(HumanCreator humanCreator, String recordBookPrefix) {
        this.humanCreator = humanCreator;
        this.recordBookPrefix = recordBookPrefix;
    }

    public Student create() {
        Sex sex = humanCreator.randomSex();
        return new Student(
                humanCreator.firstName(sex),
                humanCreator.lastName(),
                humanCreator.patronymic(sex),
                sex,
                String.format("%s-%04d", recordBookPrefix, nextNumber++));
    }
}
