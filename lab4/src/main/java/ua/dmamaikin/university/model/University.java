package ua.dmamaikin.university.model;

/** Університет — складається з елементів типу Faculty. */
public class University extends StructuralUnit<Faculty> {

    /** Порожній конструктор потрібен Jackson для відновлення об'єкта з JSON. */
    protected University() {
    }

    public University(String name, Human head) {
        super(name, head);
    }

    @Override
    public String unitType() {
        return "Університет";
    }

    @Override
    public String headTitle() {
        return "Ректор";
    }
}
