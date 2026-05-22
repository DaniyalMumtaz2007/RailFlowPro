package com.example.data;
import java.sql.*;
import java.util.*;

import static com.example.data.DBConnection.getConnection;

public class DriverDAO {
    public List<Driver> getAll() {
        List<Driver> l = new ArrayList<>();
        try(Connection c = getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM Driver")) {
            while(rs.next()) l.add(new Driver(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
        } catch(Exception e){} return l;
    }
    public void insert(Driver driver) {
        String sql = "INSERT INTO driver (Name, License_Number, Medical_Status) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, driver.getName());
            pstmt.setString(2, driver.getLicenseNumber());
            pstmt.setString(3, driver.getMedicalStatus());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean update(Driver d) {
        try(Connection c = getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Driver SET Name=?, License_Number=?, Medical_Status=? WHERE Driver_ID=?")) {
            p.setString(1, d.getName()); p.setString(2, d.getLicenseNumber()); p.setString(3, d.getMedicalStatus()); p.setInt(4, d.getDriverId());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(int id) {
        try(Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Duty_Assignment WHERE Driver_ID="+id);
            s.execute("DELETE FROM Driver WHERE Driver_ID="+id); return true;
        } catch(Exception e){return false;}
    }
}