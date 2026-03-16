package service;

import exception.*;
import model.*;
import java.util.List;

public interface TaskService {
    // Project operations
    Project createProject(String name, String description);
    Project getProject(String projectId) throws ProjectNotFoundException;
    void    viewAllProjects();

    // User operations
    User   addUser(String name, String email);
    void   viewAllUsers();

    // Task operations
    Task   addTask(String title, String description, String priority,
                   String assignedTo, String projectId,
                   String dueDate) throws ProjectNotFoundException;

    void   updateTaskStatus(String taskId, String newStatus)
            throws TaskNotFoundException, InvalidStatusException;

    void   viewTasksByProject(String projectId) throws ProjectNotFoundException;
    void   viewOverdueTasks();
    void   deleteTask(String taskId) throws TaskNotFoundException;
}