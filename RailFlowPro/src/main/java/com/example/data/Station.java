package com.example.data;

public class Station {
    private int stationId;
    private String stationName;
    private String city;
    private int platforms;

    // Constructor with ALL fields for the TableView
    public Station(int stationId, String stationName, String city, int platforms) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.city = city;
        this.platforms = platforms;
    }

    // Constructor with only primary/foreign keys for Database Inserts
    public Station(int stationId) {
        this.stationId = stationId;
    }

    public int getStationId()       { return stationId; }
    public String getStationName()  { return stationName; }
    public String getCity()         { return city; }
    public int getPlatforms()       { return platforms; }

    public String toString() {
        return stationId + " | " + stationName + " | " + city + " | Platforms: " + platforms;
    }
}
