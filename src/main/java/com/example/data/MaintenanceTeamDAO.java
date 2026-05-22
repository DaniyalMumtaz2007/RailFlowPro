package com.example.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaintenanceTeamDAO {

    public List<MaintenanceTeam> getAll() {
        List<MaintenanceTeam> list = new ArrayList<>();
        String sql = "SELECT t.Record_ID, t.Staff_ID, s.Name, t.Role " +
                     "FROM Maintenance_Team t " +
                     "JOIN Maintenance_Staff s ON t.Staff_ID = s.Staff_ID";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new MaintenanceTeam(
                    rs.getInt("Record_ID"),
                    rs.getInt("Staff_ID"),
                    rs.getString("Name"),
                    rs.getString("Role")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(MaintenanceTeam mt) {
        String sql = "INSERT INTO Maintenance_Team (Record_ID, Staff_ID, Role) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, mt.getRecordId());
            stmt.setInt(2, mt.getStaffId());
            stmt.setString(3, mt.getRole());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean delete(int recordId, int staffId) {
        String sql = "DELETE FROM Maintenance_Team WHERE Record_ID = ? AND Staff_ID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, recordId);
            stmt.setInt(2, staffId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}
