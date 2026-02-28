package com.parking.smartparking.model;

import jakarta.persistence.*;

@Entity
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String spotNumber;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    private boolean occupied;

    @ManyToOne
    @JoinColumn(name = "floor_id")
    private Floor floor;

    @OneToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    public ParkingSpot() {}

    public ParkingSpot(String spotNumber, VehicleType vehicleType, Floor floor) {
        this.spotNumber = spotNumber;
        this.vehicleType = vehicleType;
        this.floor = floor;
        this.occupied = false;
    }

    public Long getId() {
        return id;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Floor getFloor() {
        return floor;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}