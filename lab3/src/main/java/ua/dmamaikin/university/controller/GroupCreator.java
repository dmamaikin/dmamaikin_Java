package ua.dmamaikin.university.controller;

import ua.dmamaikin.university.model.Group;
import ua.dmamaikin.university.model.Human;
import ua.dmamaikin.university.model.Student;

/** Створює академічну групу, наповнену студентами (використовує {@link StudentCreator}). */
public class GroupCreator extends UnitCreator<Group, Student> {

    private final StudentCreator studentCreator;

    public GroupCreator(HumanCreator humanCreator, StudentCreator studentCreator, int studentsPerGroup) {
        super(humanCreator, studentsPerGroup);
        this.studentCreator = studentCreator;
    }

    @Override
    protected Group instantiate(String name, Human head) {
        return new Group(name, head);
    }

    /** У студента немає "назви" — ПІБ та номер залікової генеруються, план лише задає кількість. */
    @Override
    protected Student createMember(UnitPlan memberPlan) {
        return studentCreator.create();
    }

    @Override
    protected String defaultMemberName(Group unit, int index) {
        return "студент " + index;
    }
}
