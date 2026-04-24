package com.example.productivity_tracker_for_entrepreneurs.repository;
import com.example.productivity_tracker_for_entrepreneurs.model.Task;
import com.example.productivity_tracker_for_entrepreneurs.model.SubTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private final List<SubTask> subTasks = new ArrayList<>();

    private int nextTaskId = 1;
    private int nextSubTaskId = 1;

    // ════════════════════════ TASK METHODS ════════════════════════

    // CREATE
    public Task saveTask(Task task) {
        tasks.add(task);
        return task;
    }

    // READ BY ID
    public Optional<Task> findTaskById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }

    // READ BY PROJECT
    public List<Task> findTasksByProjectId(int projectId) {
        return tasks.stream()
                .filter(t -> t.getProjectId() == projectId)
                .collect(Collectors.toList());
    }

    // DELETE TASK + its SUBTASKS
    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);

        // supprimer aussi les sous-tâches liées
        subTasks.removeIf(st -> st.getParentTaskId() == id);
    }

    // ID GENERATOR
    public int getNextTaskId() {
        return nextTaskId++;
    }

    // ════════════════════════ SUBTASK METHODS ════════════════════════

    // CREATE
    public SubTask saveSubTask(SubTask subTask) {
        subTasks.add(subTask);
        return subTask;
    }

    // READ BY ID
    public Optional<SubTask> findSubTaskById(int id) {
        return subTasks.stream()
                .filter(st -> st.getId() == id)
                .findFirst();
    }

    // READ BY TASK
    public List<SubTask> findSubTasksByTaskId(int taskId) {
        return subTasks.stream()
                .filter(st -> st.getParentTaskId() == taskId)
                .collect(Collectors.toList());
    }

    // DELETE
    public void deleteSubTask(int id) {
        subTasks.removeIf(st -> st.getId() == id);
    }

    // ID GENERATOR
    public int getNextSubTaskId() {
        return nextSubTaskId++;
    }
}
