package org.example.repasop;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class AnimalController {
    @FXML private TextField txtNombre;
    @FXML private TextField txtRaza;
    @FXML private TextField txtEdad;
    @FXML private TableView<Animal> tblAnimales;
    @FXML private TableColumn<Animal,String> tableNombre,tableRaza;
    @FXML private TableColumn<Animal,Integer> tableEdad,tableID;
    CrudInplemente crud = new CrudInplemente();


    public void initialize(){
        tableID.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        tableEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        tableRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));
        tblAnimales.setItems(crud.getListaAnimales());
        try {
            crud.mostrarDatos();
        } catch (SQLException e) {
            System.out.println("Error al cargar datos iniciales: " + e.getMessage());
        }
    }
    public void btnAgregar() throws SQLException {
        try {
            String nombre = txtNombre.getText();
            String raza = txtRaza.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            Animal a = new Animal(1,nombre,raza,edad);
            crud.ingresar(a);
        }catch (NumberFormatException e){
            throw new NumberFormatException("La edad debe ser numerica" + e.getMessage());
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Los datos ingresados son incorrectos");
        }
    }
    public void btnEliminar() throws SQLException {
        Animal borrador = tblAnimales.getSelectionModel().getSelectedItem();
        if(borrador == null){
            throw new SQLException("Seleccione un elemento a editar");
        }
        try{
            crud.eliminar(borrador.getId());
        } catch (SQLException e) {
            throw new SQLException("No pudo conectar con la base de datos" + e.getMessage());
        }
    }
    public void btnActualizar() throws SQLException {
        Animal busqueda = tblAnimales.getSelectionModel().getSelectedItem();
        if(busqueda == null){
            throw new SQLException("Seleccione un elemento a editar");
        }
        try {
            //RECORDAR ESTA LINEA, SI QUIERO QUE AL SELECCIONAR UN ELEMENTO DE LA TABLA SE GUARDE SU VALOR O DATO
            String nombre = txtNombre.getText();
            String raza = txtRaza.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            Animal a = new Animal(busqueda.getId(),nombre,raza,edad);
            crud.actualizar(a);
        }catch (NumberFormatException e){
            throw new NumberFormatException("La edad debe ser numerica" + e.getMessage());
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Los datos ingresados son incorrectos"+ e.getMessage());
        } catch (SQLException e) {
            throw new SQLException("NO se puedo conectar con la base de datos" + e.getMessage());
        }
    }
    public void btnLimpiar(){
        txtEdad.clear();
        txtNombre.clear();
        txtRaza.clear();
    }
}
