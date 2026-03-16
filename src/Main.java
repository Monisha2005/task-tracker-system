import exception.*;
import service.*;
import util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskService tracker = new TaskServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== 📝 TASK TRACKER SYSTEM =====");
            System.out.println("1.  Create Project");
            System.out.println("2.  View All Projects");
            System.out.println("3.  Add User");
            System.out.println("4.  View All Users");
            System.out.println("5.  Add Task to Project");
            System.out.println("6.  Update Task Status");
            System.out.println("7.  View Tasks by Project");
            System.out.println("8.  View Overdue Tasks");
            System.out.println("9.  Delete Task");
            System.out.println("10. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Project Name: ");
                        String name = sc.nextLine();
                        if (!InputValidator.isValidName(name)) break;
                        System.out.print("Description: ");
                        String desc = sc.nextLine();
                        tracker.createProject(name, desc);
                    }
                    case 2 -> tracker.viewAllProjects();

                    case 3 -> {
                        System.out.print("User Name: ");
                        String name = sc.nextLine();
                        if (!InputValidator.isValidName(name)) break;
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        if (!InputValidator.isValidEmail(email)) break;
                        tracker.addUser(name, email);
                    }
                    case 4 -> tracker.viewAllUsers();

                    case 5 -> {
                        System.out.print("Project ID (e.g. PRJ101): ");
                        String pid = sc.nextLine();
                        System.out.print("Task Title: ");
                        String title = sc.nextLine();
                        if (!InputValidator.isValidName(title)) break;
                        System.out.print("Description: ");
                        String desc = sc.nextLine();
                        System.out.print("Priority (LOW/MEDIUM/HIGH): ");
                        String priority = sc.nextLine();
                        System.out.print("Assign To (User ID or leave blank): ");
                        String assignTo = sc.nextLine();
                        System.out.print("Due Date (yyyy-MM-dd): ");
                        String dueDate = sc.nextLine();
                        if (!dueDate.isEmpty() && !DateUtil.isValidDate(dueDate)) break;
                        tracker.addTask(title, desc, priority, assignTo, pid, dueDate);
                    }
                    case 6 -> {
                        System.out.print("Task ID (e.g. TSK1001): ");
                        String tid = sc.nextLine();
                        System.out.print("New Status (TODO/IN_PROGRESS/DONE): ");
                        String status = sc.nextLine();
                        tracker.updateTaskStatus(tid, status);
                    }
                    case 7 -> {
                        System.out.print("Project ID: ");
                        String pid = sc.nextLine();
                        tracker.viewTasksByProject(pid);
                    }
                    case 8 -> tracker.viewOverdueTasks();

                    case 9 -> {
                        System.out.print("Task ID to delete: ");
                        String tid = sc.nextLine();
                        tracker.deleteTask(tid);
                    }
                    case 10 -> {
                        System.out.println("👋 Goodbye!");
                        sc.close();
                        System.exit(0);
                    }
                    default -> System.out.println("❌ Invalid option! Choose 1-10");
                }
            } catch (ProjectNotFoundException | TaskNotFoundException |
                     InvalidStatusException e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }
        }
    }
}

