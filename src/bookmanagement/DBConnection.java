package bookmanagement;

import java.sql.*;

public class DBConnection {
    private static Connection conn = null;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bookmanagement", "root", ""
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}