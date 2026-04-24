package com.example.productivity_tracker_for_entrepreneurs.model;

import com.example.productivity_tracker_for_entrepreneurs.enums.TaskStatus;

public class SubTask {
    private int        id;
    private String     titre;
    private TaskStatus statut;
    private int        parentTaskId;


    public SubTask(int id, String titre, int parentTaskId) {
        this.id           = id;
        this.titre        = titre;
        this.statut       = TaskStatus.TODO;
        this.parentTaskId = parentTaskId;
    }

    public int        getId()           { return id; }
    public String     getTitre()        { return titre; }
    public TaskStatus getStatut()       { return statut; }
    public int        getParentTaskId() { return parentTaskId; }


    public void setTitre(String titre)       { this.titre  = titre; }
    public void setStatut(TaskStatus statut) { this.statut = statut; }

    @Override
    public String toString() {
        return "[" + statut + "] " + titre;
    }
}