package com.example.productivity_tracker_for_entrepreneurs.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    private void handleLogin() {
        try {
            Stage stage = (Stage) emailField.getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/dashboard.fxml")
            );

            stage.setScene(new Scene(loader.load(), 900, 600));
        } catch (Exception e) {
            errorLabel.setText("Erreur de chargement.");
            e.printStackTrace();
        }
    }
}