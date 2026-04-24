package com.example.productivity_tracker_for_entrepreneurs.service;
import com.example.productivity_tracker_for_entrepreneurs.enums.TaskStatus;
import com.example.productivity_tracker_for_entrepreneurs.model.SubTask;
import com.example.productivity_tracker_for_entrepreneurs.model.Task;
import com.example.productivity_tracker_for_entrepreneurs.repository.TaskRepository;

import java.util.List;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }



    public Task createTask(String titre, String description, int projectId) {
        if (titre == null || titre.isBlank())
            throw new IllegalArgumentException("Le titre de la tâche est obligatoire.");
        Task t = new Task(repository.getNextTaskId(), titre, description, projectId);
        return repository.saveTask(t);
    }

    public List<Task> getTasksByProject(int projectId) {
        return repository.findTasksByProjectId(projectId);
    }

    public Task getTaskById(int id) {
        return repository.findTaskById(id)
                .orElseThrow(() -> new RuntimeException("Tâche introuvable id=" + id));
    }

    public Task updateTask(int id, String nouveauTitre, String nouvelleDescription) {
        if (nouveauTitre == null || nouveauTitre.isBlank())
            throw new IllegalArgumentException("Le titre ne peut pas être vide.");
        Task t = getTaskById(id);
        t.setTitre(nouveauTitre);
        t.setDescription(nouvelleDescription);
        return t;
    }

    public Task updateTaskStatus(int id, TaskStatus status) {
        Task t = getTaskById(id);
        t.setStatut(status);
        return t;
    }

    public void deleteTask(int id) {
        repository.deleteTask(id);
    }



    public SubTask createSubTask(String titre, int parentTaskId) {
        if (titre == null || titre.isBlank())
            throw new IllegalArgumentException("Le titre de la sous-tâche est obligatoire.");
        // verify parent task exists before creating
        getTaskById(parentTaskId);
        SubTask st = new SubTask(repository.getNextSubTaskId(), titre, parentTaskId);
        return repository.saveSubTask(st);
    }


    public List<SubTask> getSubTasksByTask(int taskId) {
        return repository.findSubTasksByTaskId(taskId);
    }

    public SubTask updateSubTask(int id, String nouveauTitre) {
        if (nouveauTitre == null || nouveauTitre.isBlank())
            throw new IllegalArgumentException("Le titre ne peut pas être vide.");
        SubTask st = repository.findSubTaskById(id)
                .orElseThrow(() -> new RuntimeException("Sous-tâche introuvable id=" + id));
        st.setTitre(nouveauTitre);
        return st;
    }

    public SubTask updateSubTaskStatus(int id, TaskStatus status) {
        SubTask st = repository.findSubTaskById(id)
                .orElseThrow(() -> new RuntimeException("Sous-tâche introuvable id=" + id));
        st.setStatut(status);
        return st;
    }

    public void deleteSubTask(int id) {
        repository.deleteSubTask(id);
    }
}