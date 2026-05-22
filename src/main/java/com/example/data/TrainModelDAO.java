package com.example.data;
import java.sql.*;
import java.util.*;
public class TrainModelDAO {
    public List<TrainModel> getAll() {
        List<TrainModel> l = new ArrayList<>();
        try(Connection c = DBConnection.getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM Train_Model")) {
            while(rs.next()) l.add(new TrainModel(rs.getString("Model_ID"), rs.getString("Manufacturer"), rs.getString("Engine_Type"), rs.getDouble("Fuel_Capacity"), rs.getDouble("Max_Speed")));
        } catch(Exception e){} return l;
    }
    public boolean insert(TrainModel t) {
        try(Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO Train_Model VALUES(?,?,?,?,?)")) {
            p.setString(1, t.getModelId()); p.setString(2, t.getManufacturer()); p.setString(3, t.getEngineType()); p.setDouble(4, t.getFuelCapacity()); p.setDouble(5, t.getMaxSpeed());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean update(TrainModel t) {
        try(Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("UPDATE Train_Model SET Manufacturer=?, Engine_Type=?, Fuel_Capacity=?, Max_Speed=? WHERE Model_ID=?")) {
            p.setString(1, t.getManufacturer()); p.setString(2, t.getEngineType()); p.setDouble(3, t.getFuelCapacity()); p.setDouble(4, t.getMaxSpeed()); p.setString(5, t.getModelId());
            return p.executeUpdate() > 0;
        } catch(Exception e){return false;}
    }
    public boolean delete(String id) {
        try(Connection c = DBConnection.getConnection(); Statement s = c.createStatement()) {
            s.execute("DELETE FROM Duty_Assignment WHERE Schedule_ID IN (SELECT Schedule_ID FROM Schedule WHERE Serial_Number IN (SELECT Serial_Number FROM Train_Units WHERE Model_ID='"+id+"'))");
            s.execute("DELETE FROM Schedule WHERE Serial_Number IN (SELECT Serial_Number FROM Train_Units WHERE Model_ID='"+id+"')");
            s.execute("DELETE FROM Maintenance_Team WHERE Record_ID IN (SELECT Record_ID FROM Maintenance_Records WHERE Serial_Number IN (SELECT Serial_Number FROM Train_Units WHERE Model_ID='"+id+"'))");
            s.execute("DELETE FROM Maintenance_Records WHERE Serial_Number IN (SELECT Serial_Number FROM Train_Units WHERE Model_ID='"+id+"')");
            s.execute("DELETE FROM Train_Units WHERE Model_ID='"+id+"'");
            s.execute("DELETE FROM Train_Model WHERE Model_ID='"+id+"'"); return true;
        } catch(Exception e){return false;}
    }
}