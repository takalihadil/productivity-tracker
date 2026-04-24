package com.example.productivity_tracker_for_entrepreneurs.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML private Label userLabel;
    @FXML private StackPane contentArea;

    @FXML
    public void initialize() {
        userLabel.setText("Entrepreneur connecté");
    }

    @FXML
    private void showProjects() {
        loadView("project.fxml");
    }

    private void loadView(String file) {
        try {
            contentArea.getChildren().clear();
            contentArea.getChildren().add(
                    FXMLLoader.load(getClass().getResource("/view/" + file))
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML private void showTasks() {}
    @FXML private void showTeams() {}
    @FXML private void showStats() {}
    @FXML private void handleLogout() {}
}