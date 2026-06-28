package org.example.repasop;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML private TextField txUsuario;
    @FXML private TextField txtClave;
    @FXML private Label lblError;

    public void btnAcesso() throws IOException {
        String user = txUsuario.getText();
        String clave = txtClave.getText();
        if (user.trim().isEmpty() || clave.trim().isEmpty()){
            lblError.setText("Llene los dos campos");
            return;
        }
        if (!user.equals("alexis") || !clave.equals("12345")){
            lblError.setText("El usuario o contraseña esta incorrecto");
            return;
        }
        CambioVentana();
    }
    public void CambioVentana() {
        try {
            // 1. Corregido: Se añade la extensión .fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Crud.fxml"));
            Parent root = loader.load();
            Scene nuevaVentana = new Scene(root);
            // 2. Corregido: Usamos 'txtUsuario' (que sí es un componente) y '.getWindow()'
            Stage ventanaActual = (Stage) txtClave.getScene().getWindow();
            // 3. Corregido: Sintaxis correcta para asignar la escena
            ventanaActual.setScene(nuevaVentana);
            ventanaActual.show();
        }catch (Exception e){
            System.out.println("No se pudo cargar la pantalla.");
            e.printStackTrace();
        }
    }


}
