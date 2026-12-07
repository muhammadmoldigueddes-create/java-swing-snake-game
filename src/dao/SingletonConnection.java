package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonConnection {
    private static Connection connection;

    static {
        String url = System.getenv().getOrDefault(
                "SNAKE_DB_URL", "jdbc:mysql://127.0.0.1:3306/snake_db");
        String user = System.getenv("SNAKE_DB_USER");
        String password = System.getenv("SNAKE_DB_PASSWORD");

        if (user == null || password == null) {
            System.err.println("Set SNAKE_DB_USER and SNAKE_DB_PASSWORD to connect to MySQL.");
        } else {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Connection established");
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
