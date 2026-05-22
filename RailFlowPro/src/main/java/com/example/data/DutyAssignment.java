package com.example.data;

public class DutyAssignment {
    private int scheduleId;
    private int driverId;
    private String shiftType;

    // Fields for joined data
    private String driverName;
    private String originStation;
    private String destinationStation;
    private String trainSerial;
    private String departureTime;
    private String arrivalTime;

    // Full constructor for the DAO's JOIN query
    public DutyAssignment(int scheduleId, int driverId, String shiftType, String driverName,
                          String originStation, String destinationStation, String trainSerial,
                          String departureTime, String arrivalTime) {
        this.scheduleId = scheduleId;
        this.driverId = driverId;
        this.shiftType = shiftType;
        this.driverName = driverName;
        this.originStation = originStation;
        this.destinationStation = destinationStation;
        this.trainSerial = trainSerial;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public DutyAssignment(int scheduleId, int driverId, String shiftType) {
        this.scheduleId = scheduleId;
        this.driverId = driverId;
        this.shiftType = shiftType;
    }

    // Getters - These must match the strings in your PropertyValueFactory exactly
    public int getScheduleId() { return scheduleId; }
    public int getDriverId() { return driverId; }
    public String getShiftType() { return shiftType; }
    public String getDriverName() { return driverName; }
    public String getOriginStation() { return originStation; }
    public String getDestinationStation() { return destinationStation; }
    public String getTrainSerial() { return trainSerial; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
}