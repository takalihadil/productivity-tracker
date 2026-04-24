package com.example.productivity_tracker_for_entrepreneurs.controller;

import com.example.productivity_tracker_for_entrepreneurs.model.Project;
import com.example.productivity_tracker_for_entrepreneurs.repository.ProjectRepository;

import com.example.productivity_tracker_for_entrepreneurs.service.ProjectService;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class ProjectController {
    @FXML private TableView<Project> table;
    @FXML private TableColumn<Project, String> colTitre;
    @FXML private TableColumn<Project, String> colStatut;

    @FXML private TextField titreField;
    @FXML private TextArea descField;

    private final ProjectRepository repo = new ProjectRepository();
    private final ProjectService service = new ProjectService(repo);
    private final ObservableList<Project> list = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colTitre.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getTitre()));
        colStatut.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty());

        table.setItems(list);
    }

    @FXML
    private void create() {
        Project p = new Project(repo.getNextId(), titreField.getText(), descField.getText(), LocalDate.now(), 1);
        service.createProject(p);
        list.setAll(service.getAllProjects());
    }

    @FXML
    private void delete() {
        Project p = table.getSelectionModel().getSelectedItem();
        if (p != null) {
            service.deleteProject(p.getId());
            list.setAll(service.getAllProjects());
        }
    }
}

