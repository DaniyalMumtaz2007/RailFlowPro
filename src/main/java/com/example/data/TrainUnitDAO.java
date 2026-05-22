package com.example.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainUnitDAO {
    public List<TrainUnit> getAll() {
        List<TrainUnit> list = new ArrayList<>();
        String sql = "SELECT tu.Serial_Number, tu.Model_ID, tm.Manufacturer, tu.Status, tu.Commission_Date " +
                "FROM Train_Units tu JOIN Train_Model tm ON tu.Model_ID = tm.Model_ID";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new TrainUnit(
                        rs.getInt("Serial_Number"),
                        rs.getString("Model_ID"),
                        rs.getString("Manufacturer"),
                        rs.getString("Status"),
                        rs.getString("Commission_Date")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(TrainUnit tu) {
        String sql = "INSERT INTO Train_Units (Model_ID, Status, Commission_Date) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tu.getModelId());
            pstmt.setString(2, tu.getStatus());
            pstmt.setDate(3, java.sql.Date.valueOf(tu.getCommissionDate()));
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean update(TrainUnit tu) {
        String sql = "UPDATE Train_Units SET Model_ID=?, Status=?, Commission_Date=? WHERE Serial_Number=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tu.getModelId());
            pstmt.setString(2, tu.getStatus());
            pstmt.setDate(3, java.sql.Date.valueOf(tu.getCommissionDate()));
            pstmt.setInt(4, tu.getSerialNumber());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean delete(int serial) {
        // Dependencies handled by TrainModelDAO or manual cleanup
        String sql = "DELETE FROM Train_Units WHERE Serial_Number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, serial);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}