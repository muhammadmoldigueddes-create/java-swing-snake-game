package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class SingletonConnection {
    private static Connection connection;
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/snake_db", "root", "root");            System.out.println("Connection established ");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
       
    }
    public static Connection getConnection() {
        return connection;
    }
}
    

