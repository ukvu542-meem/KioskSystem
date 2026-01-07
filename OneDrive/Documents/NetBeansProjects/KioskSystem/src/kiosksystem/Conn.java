package kiosksystem;

import java.sql.*;

public class Conn {
    private static final String URL = "jdbc:mysql://localhost:3306/kiosksystem";
    private static final String USER = "root";
    private static final String PASSWORD = "waterfall121@";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
