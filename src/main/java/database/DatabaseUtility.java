package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtility {

    private static final String DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver";
    private static final String CONNECTION_URL = "jdbc:mysql://localhost:3306/student";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    static {
        try {
            Class.forName(DRIVER_CLASS_NAME);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getDatabaseConnection() {

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(
                    CONNECTION_URL,
                    USERNAME,
                    PASSWORD
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return connection;
    }
}