package ua.dmamaikin.lab5.service;

import ua.dmamaikin.lab5.model.Student;
import ua.dmamaikin.lab5.repository.StudentRepository;

import java.time.Month;
import java.util.List;

/** Бізнес-логіка: пошук студентів, що народилися в заданому місяці. */
public class BirthdayService {

    private final StudentRepository repository;

    public BirthdayService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> bornIn(Month month) {
        return repository.findByBirthMonth(month);
    }

    public int totalStudents() {
        return repository.count();
    }
}
