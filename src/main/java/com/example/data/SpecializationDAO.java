package com.example.data;
import java.sql.*;
import java.util.*;

import static com.example.data.DBConnection.getConnection;

public class SpecializationDAO {
    public List<Specialization> getAll() {
        List<Specialization> l = new ArrayList<>();
        try(Connection c = getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM Specialization")) {
            while(rs.next()) l.add(new Specialization(rs.getInt(1), rs.getString(2), rs.getString(3)));
        } catch(Exception e){} return l;
    }
    public void insert(Specialization item) {
        String sql = "INSERT INTO specialization (Specialization_Name, Salary_Grade) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getSpecializationName());
            pstmt.setString(2, item.getSalaryGrade());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public boolean update(Specialization s) {
        try(Connection c = getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Specialization SET Specialization_Name=?, Salary_Grade=? WHERE Specialization_ID=?")) {
            p.setString(1, s.getSpecializationName()); p.setString(2, s.getSalaryGrade()); p.setInt(3, s.getSpecializationId());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(int id) {
        try(Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Maintenance_Team WHERE Staff_ID IN (SELECT Staff_ID FROM Maintenance_Staff WHERE Specialization_ID="+id+")");
            s.execute("DELETE FROM Maintenance_Staff WHERE Specialization_ID="+id);
            s.execute("DELETE FROM Specialization WHERE Specialization_ID="+id); return true;
        } catch(Exception e){return false;}
    }
}