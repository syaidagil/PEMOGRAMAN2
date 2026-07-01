package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/dbantrianklinik";
    private static final String USER = "root"; // sesuaikan
    private static final String PASSWORD = ""; // sesuaikan

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
