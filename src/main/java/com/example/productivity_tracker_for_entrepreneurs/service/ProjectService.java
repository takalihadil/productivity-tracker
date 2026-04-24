package com.example.productivity_tracker_for_entrepreneurs.service;
import com.example.productivity_tracker_for_entrepreneurs.model.Project;
import com.example.productivity_tracker_for_entrepreneurs.repository.ProjectRepository;
import java.util.List;

public class ProjectService {
    private ProjectRepository repo;

    public ProjectService(ProjectRepository repo) {
        this.repo = repo;
    }

    public Project createProject(Project p) {
        return repo.save(p);
    }

    public List<Project> getAllProjects() {
        return repo.findAll();
    }

    public void deleteProject(int id) {
        repo.deleteById(id);
    }


}
