package model;

import java.time.LocalDate;

public class Task implements Comparable<Task> {
    private String     taskId;
    private String     title;
    private String     description;
    private TaskStatus status;
    private Priority   priority;
    private String     assignedTo;
    private String     projectId;
    private String     dueDate;
    private String     createdDate;

    public Task(String taskId, String title, String description,
                Priority priority, String assignedTo,
                String projectId, String dueDate) {
        this.taskId      = taskId;
        this.title       = title;
        this.description = description;
        this.status      = TaskStatus.TODO;
        this.priority    = priority;
        this.assignedTo  = assignedTo;
        this.projectId   = projectId;
        this.dueDate     = dueDate;
        this.createdDate = LocalDate.now().toString();
    }

    // Getters
    public String     getTaskId()      { return taskId; }
    public String     getTitle()       { return title; }
    public String     getDescription() { return description; }
    public TaskStatus getStatus()      { return status; }
    public Priority   getPriority()    { return priority; }
    public String     getAssignedTo()  { return assignedTo; }
    public String     getProjectId()   { return projectId; }
    public String     getDueDate()     { return dueDate; }
    public String     getCreatedDate() { return createdDate; }

    // Setter for status update
    public void setStatus(TaskStatus status) { this.status = status; }

    // Check if task is overdue
    public boolean isOverdue() {
        if (dueDate == null || dueDate.isEmpty()) return false;
        return LocalDate.parse(dueDate).isBefore(LocalDate.now())
                && status != TaskStatus.DONE;
    }

    // Sort tasks by due date (Comparable)
    @Override
    public int compareTo(Task other) {
        if (this.dueDate == null) return 1;
        if (other.dueDate == null) return -1;
        return this.dueDate.compareTo(other.dueDate);
    }

    @Override
    public String toString() {
        String overdueTag = isOverdue() ? " ⚠️ OVERDUE!" : "";
        return "  [" + taskId + "] " + title +
                "\n      Status   : " + status.display() +
                "\n      Priority : " + priority.display() +
                "\n      Assigned : " + (assignedTo != null ? assignedTo : "Unassigned") +
                "\n      Due Date : " + (dueDate != null ? dueDate : "No due date") +
                overdueTag;
    }
}