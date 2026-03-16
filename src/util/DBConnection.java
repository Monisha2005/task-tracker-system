package util;

import java.sql.*;

public class DBConnection {
    private static final String URL      = "jdbc:mysql://localhost:3306/task_tracker_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password"; // 👈 change this

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("✅ Database connected!");
            } catch (ClassNotFoundException | SQLException e) {
                System.out.println("❌ DB Connection failed: " + e.getMessage());
            }
        }
        return connection;
    }
}