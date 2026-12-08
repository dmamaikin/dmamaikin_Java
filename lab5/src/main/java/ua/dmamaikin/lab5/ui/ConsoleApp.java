package ua.dmamaikin.lab5.ui;

import ua.dmamaikin.lab5.model.Student;
import ua.dmamaikin.lab5.service.BirthdayService;
import ua.dmamaikin.lab5.service.UkrainianMonths;

import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Консольний інтерфейс: користувач вводить місяць і бачить список іменинників. */
public class ConsoleApp {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final String ROW = "| %-3s | %-38s | %-10s | %-10s |%n";
    private static final String LINE = "+-----+----------------------------------------+------------+------------+";

    private final BirthdayService service;
    private final Scanner input;

    public ConsoleApp(BirthdayService service, Scanner input) {
        this.service = service;
        this.input = input;
    }

    public void run() {
        System.out.println("Студентів у базі даних: " + service.totalStudents());
        while (true) {
            System.out.print("\nВведіть місяць (1-12 або назву, напр. \"жовтень\"), 0 - вихід: ");
            if (!input.hasNextLine()) {
                return;
            }
            String line = input.nextLine().strip();
            if (line.equals("0")) {
                System.out.println("До побачення!");
                return;
            }
            Optional<Month> month = UkrainianMonths.parse(line);
            if (month.isEmpty()) {
                System.out.println("Не вдалося розпізнати місяць \"" + line + "\".");
                continue;
            }
            show(month.get(), service.bornIn(month.get()));
        }
    }

    private void show(Month month, List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("Немає студентів, які народилися " + UkrainianMonths.inMonth(month) + ".");
            return;
        }
        System.out.println("Студенти, які народилися " + UkrainianMonths.inMonth(month)
                + " (" + students.size() + "):");
        System.out.println(LINE);
        System.out.printf(ROW, "ID", "Прізвище, ім'я, по батькові", "Народився", "Залікова");
        System.out.println(LINE);
        for (Student s : students) {
            System.out.printf(ROW, s.id(), s.fullName(), s.birthday().format(DATE), s.recordBook());
        }
        System.out.println(LINE);
    }
}
