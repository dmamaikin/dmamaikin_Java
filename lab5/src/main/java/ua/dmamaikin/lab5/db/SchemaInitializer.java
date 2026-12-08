package ua.dmamaikin.lab5.db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * При першому запуску створює таблицю студентів, виконуючи скрипт resources/database.sql.
 * Якщо таблиця вже існує, нічого не робить (дані, змінені вручну, не втрачаються).
 */
public class SchemaInitializer {

    private static final String SCRIPT = "/database.sql";
    private static final String TABLE = "STUDENT";

    private final ConnectionFactory connections;

    public SchemaInitializer(ConnectionFactory connections) {
        this.connections = connections;
    }

    public void initializeIfNeeded() {
        try (Connection connection = connections.open()) {
            if (tableExists(connection)) {
                return;
            }
            try (Statement statement = connection.createStatement()) {
                for (String sql : readStatements()) {
                    statement.execute(sql);
                }
            }
            System.out.println("Базу даних створено та заповнено зі скрипта " + SCRIPT);
        } catch (SQLException e) {
            throw new DataAccessException("Не вдалося ініціалізувати базу даних", e);
        }
    }

    private boolean tableExists(Connection connection) throws SQLException {
        DatabaseMetaData meta = connection.getMetaData();
        try (ResultSet tables = meta.getTables(null, null, TABLE, new String[]{"TABLE"})) {
            return tables.next();
        }
    }

    /** Зчитує скрипт, прибирає коментарі "--" та розбиває його на окремі SQL-команди по ";". */
    private List<String> readStatements() {
        String script;
        try (InputStream in = SchemaInitializer.class.getResourceAsStream(SCRIPT)) {
            if (in == null) {
                throw new IllegalStateException("Не знайдено " + SCRIPT);
            }
            script = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Не вдалося прочитати " + SCRIPT, e);
        }

        StringBuilder withoutComments = new StringBuilder();
        for (String line : script.split("\\R")) {
            if (!line.strip().startsWith("--")) {
                withoutComments.append(line).append('\n');
            }
        }

        List<String> statements = new ArrayList<>();
        for (String part : withoutComments.toString().split(";")) {
            if (!part.isBlank()) {
                statements.add(part.strip());
            }
        }
        return statements;
    }
}
