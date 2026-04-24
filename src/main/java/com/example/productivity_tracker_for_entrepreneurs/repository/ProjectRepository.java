package com.example.productivity_tracker_for_entrepreneurs.repository;

import com.example.productivity_tracker_for_entrepreneurs.model.Project;

import java.util.ArrayList;
import java.util.List;

public class ProjectRepository {

    private final List<Project> projects = new ArrayList<>();
    private int nextId = 1;

    public Project save(Project project) {
        projects.add(project);
        return project;
    }

    public List<Project> findAll() {
        return new ArrayList<>(projects);
    }

    public void deleteById(int id) {
        projects.removeIf(p -> p.getId() == id);
    }

    // ✅ LA MÉTHODE QUI TE MANQUE
    public int getNextId() {
        return nextId++;
    }
}