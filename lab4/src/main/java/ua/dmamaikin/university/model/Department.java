package ua.dmamaikin.university.model;

/** Кафедра — складається з елементів типу Group. */
public class Department extends StructuralUnit<Group> {

    /** Порожній конструктор потрібен Jackson для відновлення об'єкта з JSON. */
    protected Department() {
    }

    public Department(String name, Human head) {
        super(name, head);
    }

    @Override
    public String unitType() {
        return "Кафедра";
    }

    @Override
    public String headTitle() {
        return "Завідувач кафедри";
    }
}
