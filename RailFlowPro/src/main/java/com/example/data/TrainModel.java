package com.example.data;

public class TrainModel {
    private String modelId;
    private String manufacturer;
    private String engineType;
    private double fuelCapacity;
    private double maxSpeed;

    public TrainModel(String modelId, String manufacturer, String engineType, double fuelCapacity, double maxSpeed) {
        this.modelId = modelId;
        this.manufacturer = manufacturer;
        this.engineType = engineType;
        this.fuelCapacity = fuelCapacity;
        this.maxSpeed = maxSpeed;
    }

    public TrainModel(String modelId) {
        this.modelId = modelId;
    }

    public String getModelId()      { return modelId; }
    public String getManufacturer() { return manufacturer; }
    public String getEngineType()   { return engineType; }
    public double getFuelCapacity() { return fuelCapacity; }
    public double getMaxSpeed()     { return maxSpeed; }

    public String toString() {
        return modelId + " | " + manufacturer + " | " + engineType + " | Fuel: " + fuelCapacity + " | Max Speed: " + maxSpeed + " km/h";
    }
}
