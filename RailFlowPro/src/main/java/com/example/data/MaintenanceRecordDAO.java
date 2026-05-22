package com.example.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static com.example.data.DBConnection.getConnection;

public class MaintenanceRecordDAO {

    public List<MaintenanceRecord> getAll() {
        List<MaintenanceRecord> list = new ArrayList<>();
        String sql = "SELECT m.Record_ID, m.Serial_Number, t.Model_ID, m.Date, m.Total_Duration, m.Cost " +
                     "FROM Maintenance_Records m " +
                     "JOIN Train_Units t ON m.Serial_Number = t.Serial_Number";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new MaintenanceRecord(
                    rs.getInt("Record_ID"),
                    rs.getInt("Serial_Number"),
                    rs.getString("Model_ID"),
                    rs.getString("Date"),
                    rs.getDouble("Total_Duration"),
                    rs.getDouble("Cost")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void insert(MaintenanceRecord item) {
        String sql = "INSERT INTO maintenance_records (Serial_Number, Date, Total_Duration, Cost) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, item.getSerialNumber());
            pstmt.setDate(2, java.sql.Date.valueOf(item.getDate()));
            pstmt.setDouble(3, item.getTotalDuration());
            pstmt.setDouble(4, item.getCost());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public boolean delete(int recordId) {
        String sql = "DELETE FROM Maintenance_Records WHERE Record_ID = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, recordId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}
