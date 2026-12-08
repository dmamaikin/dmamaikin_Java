package ua.dmamaikin.university.model;

/** Група — складається з елементів типу Student. */
public class Group extends StructuralUnit<Student> {

    /** Порожній конструктор потрібен Jackson для відновлення об'єкта з JSON. */
    protected Group() {
    }

    public Group(String name, Human head) {
        super(name, head);
    }

    @Override
    public String unitType() {
        return "Група";
    }

    @Override
    public String headTitle() {
        return "Куратор";
    }
}
