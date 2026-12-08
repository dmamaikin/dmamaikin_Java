package ua.dmamaikin.lab5.db;

import ua.dmamaikin.lab5.config.DbSettings;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Видає нові JDBC-з'єднання з базою даних згідно з налаштуваннями. */
public class ConnectionFactory {

    private final DbSettings settings;

    public ConnectionFactory(DbSettings settings) {
        this.settings = settings;
    }

    public Connection open() throws SQLException {
        return DriverManager.getConnection(settings.url(), settings.user(), settings.password());
    }
}
