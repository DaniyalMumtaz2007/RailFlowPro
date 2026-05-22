package com.example.data;
import java.sql.*;
import java.util.*;

import static com.example.data.DBConnection.getConnection;

public class MaintenanceStaffDAO {
    public List<MaintenanceStaff> getAll() {
        List<MaintenanceStaff> l = new ArrayList<>();
        try(Connection c = getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT m.Staff_ID, m.Name, m.Specialization_ID, s.Specialization_Name, m.Certification_Level FROM Maintenance_Staff m JOIN Specialization s ON m.Specialization_ID=s.Specialization_ID")) {
            while(rs.next()) l.add(new MaintenanceStaff(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getString(5)));
        } catch(Exception e){} return l;
    }
    public void insert(MaintenanceStaff item) {
        String sql = "INSERT INTO maintenance_staff (Name, Specialization_ID, Certification_Level) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setInt(2, item.getSpecializationId());
            pstmt.setString(3, item.getCertificationLevel());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public boolean update(MaintenanceStaff ms) {
        try(Connection c = getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Maintenance_Staff SET Name=?, Specialization_ID=?, Certification_Level=? WHERE Staff_ID=?")) {
            p.setString(1, ms.getName()); p.setInt(2, ms.getSpecializationId()); p.setString(3, ms.getCertificationLevel()); p.setInt(4, ms.getStaffId());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(int id) {
        try(Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Maintenance_Team WHERE Staff_ID="+id);
            s.execute("DELETE FROM Maintenance_Staff WHERE Staff_ID="+id); return true;
        } catch(Exception e){return false;}
    }
}