package com.example.data;
import java.sql.*;
import java.util.*;

import static com.example.data.DBConnection.getConnection;

public class ScheduleDAO {
    public List<Schedule> getAll() {
        List<Schedule> l = new ArrayList<>();
        try(Connection c = getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT s.Schedule_ID, s.Route_ID, r.Origin_Station_ID, o.Station_Name AS OriginName, r.Destination_Station_ID, d.Station_Name AS DestName, s.Serial_Number, t.Model_ID, s.Departure_Time, s.Arrival_Time FROM Schedule s JOIN Route r ON s.Route_ID=r.Route_ID JOIN Station o ON r.Origin_Station_ID=o.Station_ID JOIN Station d ON r.Destination_Station_ID=d.Station_ID JOIN Train_Units t ON s.Serial_Number=t.Serial_Number")) {
            while(rs.next()) l.add(new Schedule(rs.getInt("Schedule_ID"), rs.getInt("Route_ID"), rs.getInt("Origin_Station_ID"), rs.getString("OriginName"), rs.getInt("Destination_Station_ID"), rs.getString("DestName"), rs.getInt("Serial_Number"), rs.getString("Model_ID"), rs.getString("Departure_Time"), rs.getString("Arrival_Time")));
        } catch(Exception e){} return l;
    }
    public void insert(Schedule item) {
        String sql = "INSERT INTO schedule (Route_ID, Serial_Number, Departure_Time, Arrival_Time) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, item.getRouteId());
            pstmt.setInt(2, item.getSerialNumber());
            pstmt.setTime(3, java.sql.Time.valueOf(item.getDepartureTime()));
            pstmt.setTime(4, java.sql.Time.valueOf(item.getArrivalTime()));
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public boolean update(Schedule s) {
        try(Connection c = getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Schedule SET Route_ID=?, Serial_Number=?, Departure_Time=?, Arrival_Time=? WHERE Schedule_ID=?")) {
            p.setInt(1, s.getRouteId()); p.setInt(2, s.getSerialNumber()); p.setString(3, s.getDepartureTime()); p.setString(4, s.getArrivalTime()); p.setInt(5, s.getScheduleId());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(int id) {
        try(Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Duty_Assignment WHERE Schedule_ID="+id);
            s.execute("DELETE FROM Schedule WHERE Schedule_ID="+id); return true;
        } catch(Exception e){return false;}
    }
}