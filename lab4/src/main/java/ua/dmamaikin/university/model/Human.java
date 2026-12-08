package ua.dmamaikin.university.model;

import java.util.Objects;

/** Людина: ім'я, прізвище, по батькові та стать. */
public class Human {

    private String firstName;
    private String lastName;
    private String patronymic;
    private Sex sex;

    /** Порожній конструктор потрібен Jackson для відновлення об'єкта з JSON. */
    protected Human() {
    }

    public Human(String firstName, String lastName, String patronymic, Sex sex) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
        this.sex = sex;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
    }

    /** Прізвище Ім'я По батькові. */
    public String fullName() {
        return lastName + " " + firstName + " " + patronymic;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Human human = (Human) other;
        return Objects.equals(firstName, human.firstName)
                && Objects.equals(lastName, human.lastName)
                && Objects.equals(patronymic, human.patronymic)
                && sex == human.sex;
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, patronymic, sex);
    }

    @Override
    public String toString() {
        return fullName() + " (стать: " + sex.getTitle() + ")";
    }
}
