package com.example.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StationDAO {
    public List<Station> getAll() {
        List<Station> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM Station")) {
            while (rs.next()) {
                list.add(new Station(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4)));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Station s) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement p = conn.prepareStatement("INSERT INTO Station (Station_Name, City, Platforms) VALUES (?,?,?)")) {
            p.setString(1, s.getStationName());
            p.setString(2, s.getCity());
            p.setInt(3, s.getPlatforms());
            return p.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean update(Station s) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement p = conn.prepareStatement("UPDATE Station SET Station_Name=?, City=?, Platforms=? WHERE Station_ID=?")) {
            p.setString(1, s.getStationName());
            p.setString(2, s.getCity());
            p.setInt(3, s.getPlatforms());
            p.setInt(4, s.getStationId());
            return p.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean delete(int id) {
        try (Connection conn = DBConnection.getConnection();
             Statement s = conn.createStatement()) {
            // Cleanup routes using this station
            s.execute("DELETE FROM Route WHERE Origin_Station_ID=" + id + " OR Destination_Station_ID=" + id);
            return s.executeUpdate("DELETE FROM Station WHERE Station_ID=" + id) > 0;
        } catch (SQLException e) { return false; }
    }
}