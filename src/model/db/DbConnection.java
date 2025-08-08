package model.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private final static String url = "jdbc:postgresql://localhost:5432/bank_db";
    private final static String username = "postgres";
    private final static String password = "@nuth2625&";

    public static Connection getInstance() {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to database");
        }
    }
}
