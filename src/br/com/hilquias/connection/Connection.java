package br.com.hilquias.connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection {
    private static final String URL = "JDBC:mysql://localhost:3306/smarttech";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static java.sql.Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
