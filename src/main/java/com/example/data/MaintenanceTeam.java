package com.example.data;

public class MaintenanceTeam {
    private int recordId;
    private int staffId;
    private String staffName;
    private String role;

    // Constructor with ALL fields for the TableView
    public MaintenanceTeam(int recordId, int staffId, String staffName, String role) {
        this.recordId = recordId;
        this.staffId = staffId;
        this.staffName = staffName;
        this.role = role;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public MaintenanceTeam(int recordId, int staffId, String role) {
        this.recordId = recordId;
        this.staffId = staffId;
        this.role = role;
    }

    public int getRecordId() { return recordId; }
    public int getStaffId()  { return staffId; }
    public String getStaffName() { return staffName; }
    public String getRole()  { return role; }

    public String toString() {
        return "Record: " + recordId + " | Staff: " + staffId + " | Role: " + role;
    }
}
