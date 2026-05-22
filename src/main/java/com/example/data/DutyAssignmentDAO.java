package com.example.data;
import java.sql.*;
import java.util.*;
public class DutyAssignmentDAO {
    public List<DutyAssignment> getAll() {
        List<DutyAssignment> l = new ArrayList<>();
        try(Connection c = DBConnection.getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT da.Schedule_ID, da.Driver_ID, da.Shift_Type, d.Name AS DriverName, s.Serial_Number AS Train_Serial, s.Departure_Time, s.Arrival_Time, st1.Station_Name AS FromStation, st2.Station_Name AS ToStation FROM Duty_Assignment da JOIN Driver d ON da.Driver_ID=d.Driver_ID JOIN Schedule s ON da.Schedule_ID=s.Schedule_ID JOIN Route r ON s.Route_ID=r.Route_ID JOIN Station st1 ON r.Origin_Station_ID=st1.Station_ID JOIN Station st2 ON r.Destination_Station_ID=st2.Station_ID")) {
            while(rs.next()) l.add(new DutyAssignment(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(8), rs.getString(9), rs.getString(5), rs.getString(6), rs.getString(7)));
        } catch(Exception e){} return l;
    }
    public boolean insert(DutyAssignment da) {
        try(Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO Duty_Assignment VALUES(?,?,?)")) {
            p.setInt(1, da.getScheduleId()); p.setInt(2, da.getDriverId()); p.setString(3, da.getShiftType());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean update(DutyAssignment da, int oldSch, int oldDr) {
        try(Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Duty_Assignment SET Schedule_ID=?, Driver_ID=?, Shift_Type=? WHERE Schedule_ID=? AND Driver_ID=?")) {
            p.setInt(1, da.getScheduleId()); p.setInt(2, da.getDriverId()); p.setString(3, da.getShiftType()); p.setInt(4, oldSch); p.setInt(5, oldDr);
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(int sId, int dId) {
        try(Connection c = DBConnection.getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Duty_Assignment WHERE Schedule_ID="+sId+" AND Driver_ID="+dId); return true;
        } catch(Exception e){return false;}
    }
}