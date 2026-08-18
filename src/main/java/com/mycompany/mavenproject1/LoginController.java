package com.mycompany.mavenproject1;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class LoginController implements Initializable { 
 
    @FXML 
    private Button iniciarSesionBtn; 
     
    /** 
     * Initializes the controller class. 
     */ 
    @Override 
    public void initialize(URL url, ResourceBundle rb) { 
        // TODO 
        iniciarSesionBtn.setOnAction(event -> handleLogin()); 
    } 
 
    @FXML 
    private void handleLogin() { 
        try { 
            // Cargar el FXML del tablero 
           FXMLLoader loader = new FXMLLoader(
    getClass().getResource("/com/mycompany/mavenproject1/Tablero.fxml")
);
            Parent root = loader.load(); 
             
            // Crear una nueva escena 
            Scene scene = new Scene(root, 1024, 700); 
             
            // Obtener la ventana actual (Stage) actual 
            Stage currentStage = (Stage) iniciarSesionBtn.getScene().getWindow(); 
             
            // Crear una nueva ventana para el tablero 
            Stage kanbanStage = new Stage(); 
            kanbanStage.setTitle("Tablero Kanban"); 
            kanbanStage.setScene(scene); 
             
            // Cerrar la ventana de login 
            currentStage.close(); 
             
            // Mostrar el tablero 
            kanbanStage.show(); 
             
                } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    }
}   