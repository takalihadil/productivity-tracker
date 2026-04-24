package com.example.productivity_tracker_for_entrepreneurs.model;

import com.example.productivity_tracker_for_entrepreneurs.enums.ProjectStatus;

import java.time.LocalDate;

public class Project {

    private int id;
    private String titre;
    private String description;
    private LocalDate dateLimite;
    private ProjectStatus statut;

    public Project(int id, String titre, String description, LocalDate dateLimite, int ownerId) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.dateLimite = dateLimite;
        this.statut = ProjectStatus.ACTIVE;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }

    // ✅ IMPORTANT : retourne ENUM
    public ProjectStatus getStatut() { return statut; }
}