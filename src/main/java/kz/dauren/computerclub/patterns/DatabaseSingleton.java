package kz.dauren.computerclub.patterns;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseSingleton {

    private static DatabaseSingleton instance;
    private Connection connection;

    private static final String URL =
            "jdbc:postgresql://localhost:5432/computer_club";
    private static final String USER =
            System.getenv("DB_USERNAME");
    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    private DatabaseSingleton() {
        try {
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Cannot connect to database", e);
        }
    }

    public static synchronized DatabaseSingleton getInstance() {
        if (instance == null) {
            instance = new DatabaseSingleton();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}