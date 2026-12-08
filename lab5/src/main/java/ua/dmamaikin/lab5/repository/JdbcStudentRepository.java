package ua.dmamaikin.lab5.repository;

import ua.dmamaikin.lab5.db.ConnectionFactory;
import ua.dmamaikin.lab5.db.DataAccessException;
import ua.dmamaikin.lab5.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

/**
 * Реалізація через JDBC. Вибірку за місяцем робить сама СУБД:
 * SQL-запит формується з параметром — номером місяця, який обрав користувач.
 */
public class JdbcStudentRepository implements StudentRepository {

    private static final String FIND_BY_MONTH = """
            SELECT id, surname, name, patronymic, birthday, record_book
            FROM student
            WHERE EXTRACT(MONTH FROM birthday) = ?
            ORDER BY EXTRACT(DAY FROM birthday), surname
            """;

    private static final String COUNT = "SELECT COUNT(*) FROM student";

    private final ConnectionFactory connections;

    public JdbcStudentRepository(ConnectionFactory connections) {
        this.connections = connections;
    }

    @Override
    public List<Student> findByBirthMonth(Month month) {
        try (Connection connection = connections.open();
             PreparedStatement query = connection.prepareStatement(FIND_BY_MONTH)) {
            query.setInt(1, month.getValue());
            try (ResultSet rows = query.executeQuery()) {
                List<Student> result = new ArrayList<>();
                while (rows.next()) {
                    result.add(toStudent(rows));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Помилка пошуку студентів за місяцем " + month, e);
        }
    }

    @Override
    public int count() {
        try (Connection connection = connections.open();
             PreparedStatement query = connection.prepareStatement(COUNT);
             ResultSet rows = query.executeQuery()) {
            return rows.next() ? rows.getInt(1) : 0;
        } catch (SQLException e) {
            throw new DataAccessException("Помилка підрахунку студентів", e);
        }
    }

    private static Student toStudent(ResultSet row) throws SQLException {
        return new Student(
                row.getInt("id"),
                row.getString("surname"),
                row.getString("name"),
                row.getString("patronymic"),
                row.getObject("birthday", LocalDate.class),
                row.getString("record_book").trim());
    }
}
