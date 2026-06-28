package org.example.repasop;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CrudInplemente implements CrudInt{
    private ObservableList<Animal> listaAnimales = FXCollections.observableArrayList();

    public void mostrarDatos() throws SQLException {
        try{
            listaAnimales.clear();
            String sql = "SELECT * FROM animales";
            Connection conn = Conexion.getConexion();
            PreparedStatement pr = conn.prepareStatement(sql);
            ResultSet rs = pr.executeQuery();
            while (rs.next()){
                Animal a = new Animal(rs.getInt("id"),rs.getString("nombre"),rs.getString("raza"),rs.getInt("edad"));
                listaAnimales.add(a);
            }
        }catch (SQLException e){
            throw new SQLException("No se pudo conectar con la base de datos.");
        }
    }
    @Override
    public void ingresar(Animal animals) throws SQLException {
        try{
            Connection conn = Conexion.getConexion();
            String sql = "INSERT INTO animales(nombre,edad,raza)VALUES(?,?,?)";
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1,animals.getNombre());
            prep.setInt(2,animals.getEdad());
            prep.setString(3,animals.getRaza());
            prep.executeUpdate();
            mostrarDatos();

        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Los campos no estan bien ingresados"+e.getMessage());
        }

    }

    @Override
    public void eliminar(int id) throws SQLException {
        try {
            String sql = "DELETE FROM animales WHERE id = ?";
            Connection conn = Conexion.getConexion();
            PreparedStatement pr = conn.prepareStatement(sql);
            pr.setInt(1,id);
            pr.executeUpdate();
            mostrarDatos();

        }catch (SQLException e){
            throw new SQLException("NO se puedo conectar a la base de datos");
        }

    }

    @Override
    public void actualizar(Animal animals) throws SQLException {
        String sql = "UPDATE animales SET nombre= ? edad = ? raza = ? WHERE id = ?";
        Connection conn = Conexion.getConexion();
        PreparedStatement pr = conn.prepareStatement(sql);
        pr.setString(1,animals.getNombre());
        pr.setInt(2,animals.getEdad());
        pr.setString(3,animals.getRaza());
        pr.setInt(4,animals.getId());
        pr.executeUpdate();
        mostrarDatos();
    }
    public ObservableList<Animal> getListaAnimales(){
        return listaAnimales;
    }
}
