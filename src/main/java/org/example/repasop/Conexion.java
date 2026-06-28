package org.example.repasop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url ="jdbc:postgresql://localhost:5432/animals_db";
    private static final String user ="postgres";
    private static final String clave ="1234";

    public static Connection getConexion() throws SQLException{
        try{
            return DriverManager.getConnection(url,user,clave);
        } catch (SQLException e) {
            throw new SQLException("NO se puedo conectar a la base de datos");
        }
    }
}
