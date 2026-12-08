package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Faculty;
import ua.dmamaikin.university.model.Human;
import ua.dmamaikin.university.model.University;

/** Створює університет з факультетами (використовує {@link FacultyCreator}). */
public class UniversityCreator extends UnitCreator<University, Faculty> {

    private final FacultyCreator facultyCreator;

    public UniversityCreator(HumanCreator humanCreator, FacultyCreator facultyCreator, int facultiesPerUniversity) {
        super(humanCreator, facultiesPerUniversity);
        this.facultyCreator = facultyCreator;
    }

    @Override
    protected University instantiate(String name, Human head) {
        return new University(name, head);
    }

    @Override
    protected Faculty createMember(UnitPlan memberPlan) {
        return facultyCreator.create(memberPlan);
    }

    @Override
    protected String defaultMemberName(University unit, int index) {
        return "Факультет №" + index;
    }
}
