package com.example.data;
import java.sql.*;
import java.util.*;

import static com.example.data.DBConnection.getConnection;

public class RouteDAO {
    public List<Route> getAll() {
        List<Route> l = new ArrayList<>();
        try(Connection c = getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT r.*, o.Station_Name AS OriginName, d.Station_Name AS DestName FROM Route r JOIN Station o ON r.Origin_Station_ID=o.Station_ID JOIN Station d ON r.Destination_Station_ID=d.Station_ID")) {
            while(rs.next()) l.add(new Route(rs.getInt("Route_ID"), rs.getInt("Origin_Station_ID"), rs.getString("OriginName"), rs.getInt("Destination_Station_ID"), rs.getString("DestName"), rs.getDouble("Distance")));
        } catch(Exception e){} return l;
    }
    public void insert(Route route) {
        String sql = "INSERT INTO route (Origin_Station_ID, Destination_Station_ID, Distance) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, route.getOriginStationId());
            pstmt.setInt(2, route.getDestinationStationId());
            pstmt.setDouble(3, route.getDistance());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean update(Route r) {
        try(Connection c = getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Route SET Origin_Station_ID=?, Destination_Station_ID=?, Distance=? WHERE Route_ID=?")) {
            p.setInt(1, r.getOriginStationId()); p.setInt(2, r.getDestinationStationId()); p.setDouble(3, r.getDistance()); p.setInt(4, r.getRouteId());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(int id) {
        try(Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Duty_Assignment WHERE Schedule_ID IN (SELECT Schedule_ID FROM Schedule WHERE Route_ID="+id+")");
            s.execute("DELETE FROM Schedule WHERE Route_ID="+id);
            s.execute("DELETE FROM Route WHERE Route_ID="+id); return true;
        } catch(Exception e){return false;}
    }
}