package com.example.data;

public class Route {
    private int routeId;
    private int originStationId;
    private String originStationName;
    private int destinationStationId;
    private String destinationStationName;
    private double distance;

    // Constructor with ALL fields for the TableView
    public Route(int routeId, int originStationId, String originStationName, int destinationStationId, String destinationStationName, double distance) {
        this.routeId = routeId;
        this.originStationId = originStationId;
        this.originStationName = originStationName;
        this.destinationStationId = destinationStationId;
        this.destinationStationName = destinationStationName;
        this.distance = distance;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public Route(int routeId, int originStationId, int destinationStationId, double distance) {
        this.routeId = routeId;
        this.originStationId = originStationId;
        this.destinationStationId = destinationStationId;
        this.distance = distance;
    }

    public int getRouteId()               { return routeId; }
    public int getOriginStationId()       { return originStationId; }
    public String getOriginStationName()  { return originStationName; }
    public int getDestinationStationId()  { return destinationStationId; }
    public String getDestinationStationName() { return destinationStationName; }
    public double getDistance()           { return distance; }

    public String toString() {
        return routeId + " | Origin: " + originStationId + " | Destination: " + destinationStationId + " | Distance: " + distance + " km";
    }
}
