package dao;

import model.Project;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class ProjectDAO {

    public void insertProject(Project p) {
        String sql = "INSERT INTO projects VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getProjectId());
            ps.setString(2, p.getProjectName());
            ps.setString(3, p.getDescription());
            ps.setString(4, p.getCreatedDate());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Insert project failed: " + e.getMessage());
        }
    }

    public Map<String, Project> loadAllProjects() {
        Map<String, Project> map = new HashMap<>();
        String sql = "SELECT * FROM projects";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Project p = new Project(
                        rs.getString("project_id"),
                        rs.getString("project_name"),
                        rs.getString("description")
                );
                map.put(p.getProjectId(), p);
            }
        } catch (SQLException e) {
            System.out.println("❌ Load projects failed: " + e.getMessage());
        }
        return map;
    }
}