package com.parking.smartparking.dto;

import java.time.LocalDateTime;

public class ActiveParkingResponse {

    private String licenseNumber;
    private String vehicleType;
    private String spotNumber;
    private int floorNumber;
    private LocalDateTime entryTime;

    public ActiveParkingResponse(String licenseNumber,
                                 String vehicleType,
                                 String spotNumber,
                                 int floorNumber,
                                 LocalDateTime entryTime) {
        this.licenseNumber = licenseNumber;
        this.vehicleType = vehicleType;
        this.spotNumber = spotNumber;
        this.floorNumber = floorNumber;
        this.entryTime = entryTime;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}
