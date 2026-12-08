package ua.dmamaikin.lab5;

import ua.dmamaikin.lab5.config.DbSettings;
import ua.dmamaikin.lab5.db.ConnectionFactory;
import ua.dmamaikin.lab5.db.SchemaInitializer;
import ua.dmamaikin.lab5.repository.JdbcStudentRepository;
import ua.dmamaikin.lab5.service.BirthdayService;
import ua.dmamaikin.lab5.ui.ConsoleApp;

import java.util.Scanner;

/**
 * Лабораторна робота 5. JDBC.
 * Виведення інформації про студентів, які народилися в обраному місяці.
 */
public class Main {

    public static void main(String[] args) {
        ConnectionFactory connections = new ConnectionFactory(DbSettings.load());
        new SchemaInitializer(connections).initializeIfNeeded();

        BirthdayService service = new BirthdayService(new JdbcStudentRepository(connections));
        new ConsoleApp(service, new Scanner(System.in)).run();
    }
}
