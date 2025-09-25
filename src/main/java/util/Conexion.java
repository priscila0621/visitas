package util;

import com.sun.jdi.connect.spi.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private final static String URL = "jdbc:postgresql://localhost:5432/Visitas";
    private final static String USER = "postgres";
    private final static String PASSWORD = "Priscila1979";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
