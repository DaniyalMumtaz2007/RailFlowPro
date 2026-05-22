package com.example.data;

public class Schedule {
    private int scheduleId;
    private int routeId;
    private int originStationId;
    private String originStationName;
    private int destinationStationId;
    private String destinationStationName;
    private int serialNumber;
    private String modelId;
    private String departureTime;
    private String arrivalTime;

    // Constructor with ALL fields for the TableView
    public Schedule(int scheduleId, int routeId, int originStationId, String originStationName, 
                    int destinationStationId, String destinationStationName, 
                    int serialNumber, String modelId, String departureTime, String arrivalTime) {
        this.scheduleId = scheduleId;
        this.routeId = routeId;
        this.originStationId = originStationId;
        this.originStationName = originStationName;
        this.destinationStationId = destinationStationId;
        this.destinationStationName = destinationStationName;
        this.serialNumber = serialNumber;
        this.modelId = modelId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public Schedule(int scheduleId, int routeId, int serialNumber, String departureTime, String arrivalTime) {
        this.scheduleId = scheduleId;
        this.routeId = routeId;
        this.serialNumber = serialNumber;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public int getScheduleId()      { return scheduleId; }
    public int getRouteId()         { return routeId; }
    public int getOriginStationId() { return originStationId; }
    public String getOriginStationName() { return originStationName; }
    public int getDestinationStationId() { return destinationStationId; }
    public String getDestinationStationName() { return destinationStationName; }
    public int getSerialNumber()    { return serialNumber; }
    public String getModelId()      { return modelId; }
    public String getDepartureTime(){ return departureTime; }
    public String getArrivalTime()  { return arrivalTime; }

    public String toString() {
        return scheduleId + " | Route: " + routeId + " | Train: " + serialNumber + " | Departs: " + departureTime + " | Arrives: " + arrivalTime;
    }
}
