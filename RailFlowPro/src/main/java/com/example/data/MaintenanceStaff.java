package com.example.data;

public class MaintenanceStaff {
    private int staffId;
    private String name;
    private int specializationId;
    private String specializationName;
    private String certificationLevel;

    // Constructor with ALL fields for the TableView
    public MaintenanceStaff(int staffId, String name, int specializationId, String specializationName, String certificationLevel) {
        this.staffId = staffId;
        this.name = name;
        this.specializationId = specializationId;
        this.specializationName = specializationName;
        this.certificationLevel = certificationLevel;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public MaintenanceStaff(int staffId, String name, int specializationId, String certificationLevel) {
        this.staffId = staffId;
        this.name = name;
        this.specializationId = specializationId;
        this.certificationLevel = certificationLevel;
    }

    public int getStaffId()             { return staffId; }
    public String getName()             { return name; }
    public int getSpecializationId()    { return specializationId; }
    public String getSpecializationName() { return specializationName; }
    public String getCertificationLevel(){ return certificationLevel; }

    public String toString() {
        return staffId + " | " + name + " | Specialization: " + specializationId + " | Cert: " + certificationLevel;
    }
}
