package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/my_database?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "aru$#@2014";

    private static Connection connection = null;

    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                } catch (ClassNotFoundException e) {
                    System.err.println("DB объявляет: Предупреждение! Драйвер не найден через Class.forName, пробуем прямое подключение...");
                }
                
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("DB объявляет: Соединение с базой данных успешно установлено.");
            }
        } catch (SQLException e) {
            System.err.println("DB объявляет: Ошибка при подключении к базе данных! " + e.getMessage());
            throw e;
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                    System.out.println("DB объявляет: Соединение с базой данных успешно закрыто.");
                }
            } catch (SQLException e) {
                System.err.println("DB объявляет: Ошибка при закрытии соединения. " + e.getMessage());
            }
        }
    }
}