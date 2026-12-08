package ua.dmamaikin.university.model;

/** Університет — складається з елементів типу Faculty. */
public class University extends StructuralUnit<Faculty> {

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
