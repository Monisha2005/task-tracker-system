package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private String projectId;
    private String projectName;
    private String description;
    private String createdDate;
    private List<Task> tasks;

    public Project(String projectId, String projectName, String description) {
        this.projectId   = projectId;
        this.projectName = projectName;
        this.description = description;
        this.createdDate = LocalDate.now().toString();
        this.tasks       = new ArrayList<>();
    }

    // Getters
    public String getProjectId()   { return projectId; }
    public String getProjectName() { return projectName; }
    public String getDescription() { return description; }
    public String getCreatedDate() { return createdDate; }
    public List<Task> getTasks()   { return tasks; }

    public void addTask(Task task) { tasks.add(task); }

    @Override
    public String toString() {
        return "📁 [" + projectId + "] " + projectName +
                " | Tasks: " + tasks.size() +
                " | Created: " + createdDate;
    }
}