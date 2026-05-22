package com.example.data;

public class MaintenanceRecord {
    private int recordId;
    private int serialNumber;
    private String modelId; // extra field
    private String date;
    private double totalDuration;
    private double cost;

    // Constructor with ALL fields for the TableView
    public MaintenanceRecord(int recordId, int serialNumber, String modelId, String date, double totalDuration, double cost) {
        this.recordId = recordId;
        this.serialNumber = serialNumber;
        this.modelId = modelId;
        this.date = date;
        this.totalDuration = totalDuration;
        this.cost = cost;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public MaintenanceRecord(int recordId, int serialNumber, String date, double totalDuration, double cost) {
        this.recordId = recordId;
        this.serialNumber = serialNumber;
        this.date = date;
        this.totalDuration = totalDuration;
        this.cost = cost;
    }

    public int getRecordId()        { return recordId; }
    public int getSerialNumber()    { return serialNumber; }
    public String getModelId()      { return modelId; }
    public String getDate()         { return date; }
    public double getTotalDuration(){ return totalDuration; }
    public double getCost()         { return cost; }

    public String toString() {
        return recordId + " | Train: " + serialNumber + " | Date: " + date + " | Duration: " + totalDuration + "h | Cost: " + cost;
    }
}
