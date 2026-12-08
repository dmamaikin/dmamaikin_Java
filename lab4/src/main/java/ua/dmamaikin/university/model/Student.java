package ua.dmamaikin.university.model;

import java.util.Objects;

/** Студент — це людина, яка має номер залікової книжки. */
public class Student extends Human {

    private String recordBookNumber;

    /** Порожній конструктор потрібен Jackson для відновлення об'єкта з JSON. */
    protected Student() {
    }

    public Student(String firstName, String lastName, String patronymic, Sex sex, String recordBookNumber) {
        super(firstName, lastName, patronymic, sex);
        this.recordBookNumber = recordBookNumber;
    }

    public String getRecordBookNumber() {
        return recordBookNumber;
    }

    public void setRecordBookNumber(String recordBookNumber) {
        this.recordBookNumber = recordBookNumber;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other)
                && Objects.equals(recordBookNumber, ((Student) other).recordBookNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), recordBookNumber);
    }

    @Override
    public String toString() {
        return fullName() + ", залікова № " + recordBookNumber;
    }
}
