package org.example.repasop;

import java.sql.SQLException;

public interface CrudInt {
    void ingresar(Animal animals) throws SQLException;
    void eliminar(int id) throws SQLException;
    void actualizar(Animal animals) throws SQLException;
}
