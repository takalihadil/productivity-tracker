package com.example.productivity_tracker_for_entrepreneurs.model;

import com.example.productivity_tracker_for_entrepreneurs.enums.TaskStatus;

public class Task {

    private int id;
    private String titre;
    private String description;
    private TaskStatus statut;
    private int projectId;
    private int assignedUserId;

    // ── CONSTRUCTEUR ─────────────────────
    public Task(int id, String titre, String description, int projectId) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.projectId = projectId;
        this.statut = TaskStatus.TODO;
        this.assignedUserId = -1;
    }

    // ── GETTERS (OBLIGATOIRES) ───────────
    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatut() {
        return statut;
    }

    public int getProjectId() {
        return projectId;
    }

    public int getAssignedUserId() {
        return assignedUserId;
    }

    // ── SETTERS ──────────────────────────
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatut(TaskStatus statut) {
        this.statut = statut;
    }

    public void setAssignedUserId(int userId) {
        this.assignedUserId = userId;
    }

    @Override
    public String toString() {
        return "[" + statut + "] " + titre;
    }
}