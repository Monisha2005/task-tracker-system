package dao;

import model.*;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class TaskDAO {

    public void insertTask(Task t) {
        String sql = "INSERT INTO tasks VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, t.getTaskId());
            ps.setString(2, t.getTitle());
            ps.setString(3, t.getDescription());
            ps.setString(4, t.getStatus().name());
            ps.setString(5, t.getPriority().name());
            ps.setString(6, t.getAssignedTo());
            ps.setString(7, t.getProjectId());
            ps.setString(8, t.getDueDate());
            ps.setString(9, t.getCreatedDate());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Insert task failed: " + e.getMessage());
        }
    }

    public void updateTaskStatus(String taskId, String status) {
        String sql = "UPDATE tasks SET status = ? WHERE task_id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, taskId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Update status failed: " + e.getMessage());
        }
    }

    public List<Task> getTasksByProject(String projectId) {
        List<Task> list = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE project_id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, projectId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Task t = new Task(
                        rs.getString("task_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        Priority.valueOf(rs.getString("priority")),
                        rs.getString("assigned_to"),
                        rs.getString("project_id"),
                        rs.getString("due_date")
                );
                t.setStatus(TaskStatus.valueOf(rs.getString("status")));
                list.add(t);
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch tasks failed: " + e.getMessage());
        }
        return list;
    }

    public Map<String, Task> loadAllTasks() {
        Map<String, Task> map = new HashMap<>();
        String sql = "SELECT * FROM tasks";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Task t = new Task(
                        rs.getString("task_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        Priority.valueOf(rs.getString("priority")),
                        rs.getString("assigned_to"),
                        rs.getString("project_id"),
                        rs.getString("due_date")
                );
                t.setStatus(TaskStatus.valueOf(rs.getString("status")));
                map.put(t.getTaskId(), t);
            }
        } catch (SQLException e) {
            System.out.println("❌ Load tasks failed: " + e.getMessage());
        }
        return map;
    }

    public void deleteTask(String taskId) {
        String sql = "DELETE FROM tasks WHERE task_id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, taskId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Delete task failed: " + e.getMessage());
        }
    }
}