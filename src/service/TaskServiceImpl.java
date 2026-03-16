package service;

import exception.*;
import model.*;
import dao.*;
import java.util.*;

public class TaskServiceImpl implements TaskService {

    private Map<String, Project> projects = new HashMap<>();
    private Map<String, Task>    tasks    = new HashMap<>();
    private Map<String, User>    users    = new HashMap<>();

    private ProjectDAO projectDAO = new ProjectDAO();
    private TaskDAO    taskDAO    = new TaskDAO();

    private int projectCounter = 101;
    private int taskCounter    = 1001;
    private int userCounter    = 1;

    public TaskServiceImpl() {
        this.projects = projectDAO.loadAllProjects();
        this.tasks    = taskDAO.loadAllTasks();
        projectCounter += projects.size();
        taskCounter    += tasks.size();
        System.out.println("✅ Loaded " + projects.size() + " projects and "
                + tasks.size() + " tasks from database.");
    }

    @Override
    public Project createProject(String name, String description) {
        String projectId = "PRJ" + projectCounter++;
        Project project  = new Project(projectId, name, description);
        projects.put(projectId, project);
        projectDAO.insertProject(project);
        System.out.println("✅ Project created! ID: " + projectId);
        return project;
    }

    @Override
    public Project getProject(String projectId) throws ProjectNotFoundException {
        Project project = projects.get(projectId);
        if (project == null)
            throw new ProjectNotFoundException("Project not found: " + projectId);
        return project;
    }

    @Override
    public void viewAllProjects() {
        if (projects.isEmpty()) {
            System.out.println("No projects found!"); return;
        }
        System.out.println("\n📁 ALL PROJECTS:");
        System.out.println("─────────────────────────────");
        projects.values().forEach(System.out::println);
        System.out.println();
    }

    @Override
    public User addUser(String name, String email) {
        String userId = "USR" + userCounter++;
        User user     = new User(userId, name, email);
        users.put(userId, user);
        System.out.println("✅ User added! ID: " + userId);
        return user;
    }

    @Override
    public void viewAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found!"); return;
        }
        System.out.println("\n👥 ALL USERS:");
        System.out.println("─────────────────────────────");
        users.values().forEach(System.out::println);
        System.out.println();
    }

    @Override
    public Task addTask(String title, String description, String priority,
                        String assignedTo, String projectId,
                        String dueDate) throws ProjectNotFoundException {
        getProject(projectId); // Validates project exists
        String taskId = "TSK" + taskCounter++;
        Priority p    = Priority.valueOf(priority.toUpperCase());
        Task task     = new Task(taskId, title, description,
                p, assignedTo, projectId, dueDate);
        tasks.put(taskId, task);
        projects.get(projectId).addTask(task);
        taskDAO.insertTask(task);
        System.out.println("✅ Task created! ID: " + taskId);
        return task;
    }

    @Override
    public void updateTaskStatus(String taskId, String newStatus)
            throws TaskNotFoundException, InvalidStatusException {
        Task task = tasks.get(taskId);
        if (task == null)
            throw new TaskNotFoundException("Task not found: " + taskId);
        try {
            TaskStatus status = TaskStatus.valueOf(newStatus.toUpperCase());
            task.setStatus(status);
            taskDAO.updateTaskStatus(taskId, status.name());
            System.out.println("✅ Task status updated to: " + status.display());
        } catch (IllegalArgumentException e) {
            throw new InvalidStatusException(
                    "Invalid status! Use: TODO, IN_PROGRESS, DONE");
        }
    }

    @Override
    public void viewTasksByProject(String projectId) throws ProjectNotFoundException {
        Project project = getProject(projectId);
        List<Task> taskList = taskDAO.getTasksByProject(projectId);
        Collections.sort(taskList); // Sort by due date (Comparable)
        System.out.println("\n📋 TASKS FOR: " + project.getProjectName());
        System.out.println("─────────────────────────────");
        if (taskList.isEmpty()) {
            System.out.println("No tasks found for this project!");
        } else {
            taskList.forEach(System.out::println);
        }
        System.out.println();
    }

    @Override
    public void viewOverdueTasks() {
        System.out.println("\n⚠️  OVERDUE TASKS:");
        System.out.println("─────────────────────────────");
        long count = tasks.values().stream()
                .filter(Task::isOverdue)
                .peek(System.out::println)
                .count();
        if (count == 0) System.out.println("🎉 No overdue tasks!");
        System.out.println();
    }

    @Override
    public void deleteTask(String taskId) throws TaskNotFoundException {
        if (!tasks.containsKey(taskId))
            throw new TaskNotFoundException("Task not found: " + taskId);
        tasks.remove(taskId);
        taskDAO.deleteTask(taskId);
        System.out.println("✅ Task deleted successfully!");
    }
}