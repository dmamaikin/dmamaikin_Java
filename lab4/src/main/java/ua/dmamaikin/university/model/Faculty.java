package ua.dmamaikin.university.model;

/** Факультет — складається з елементів типу Department. */
public class Faculty extends StructuralUnit<Department> {

    public Faculty(String name, Human head) {
        super(name, head);
    }

    @Override
    public String unitType() {
        return "Факультет";
    }

    @Override
    public String headTitle() {
        return "Декан";
    }
}
