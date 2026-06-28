package org.example.repasop;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args) throws SQLException {
        Connection con = Conexion.getConexion();
        System.out.println(con);
    }
}
