package com.example.data;

public class Driver {
    private int driverId;
    private String name;
    private String licenseNumber;
    private String medicalStatus;

    // Constructor with ALL fields for the TableView
    public Driver(int driverId, String name, String licenseNumber, String medicalStatus) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.medicalStatus = medicalStatus;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public Driver(int driverId) {
        this.driverId = driverId;
    }

    public int getDriverId()        { return driverId; }
    public String getName()         { return name; }
    public String getLicenseNumber(){ return licenseNumber; }
    public String getMedicalStatus(){ return medicalStatus; }

    public String toString() {
        return driverId + " | " + name + " | License: " + licenseNumber + " | Medical: " + medicalStatus;
    }
}
