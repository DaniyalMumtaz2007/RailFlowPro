package com.example.data;

public class TrainUnit {
    private int serialNumber;
    private String modelId;
    private String manufacturer;
    private String status;
    private String commissionDate;

    // Constructor with ALL fields for the TableView
    public TrainUnit(int serialNumber, String modelId, String manufacturer, String status, String commissionDate) {
        this.serialNumber = serialNumber;
        this.modelId = modelId;
        this.manufacturer = manufacturer;
        this.status = status;
        this.commissionDate = commissionDate;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public TrainUnit(int serialNumber, String modelId, String status, String commissionDate) {
        this.serialNumber = serialNumber;
        this.modelId = modelId;
        this.status = status;
        this.commissionDate = commissionDate;
    }

    public int getSerialNumber()      { return serialNumber; }
    public String getModelId()        { return modelId; }
    public String getManufacturer()   { return manufacturer; }
    public String getStatus()         { return status; }
    public String getCommissionDate() { return commissionDate; }

    public String toString() {
        return serialNumber + " | Model: " + modelId + " | Status: " + status + " | Commissioned: " + commissionDate;
    }
}
