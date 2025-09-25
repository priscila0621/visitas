package run;

import com.sun.jdi.connect.spi.Connection;
import util.Conexion;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection conn = null;
        conn = Conexion.getConnection();
        if (conn != null) {
            System.out.println("Conectado");
        }else{
            System.out.println("No Conectado");
        }

    }
}
