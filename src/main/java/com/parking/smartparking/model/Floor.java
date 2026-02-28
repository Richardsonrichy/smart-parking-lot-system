package com.parking.smartparking.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "floor")
public class Floor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int floorNumber;

    // Prevent infinite JSON recursion
    @JsonIgnore
    @OneToMany(mappedBy = "floor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ParkingSpot> parkingSpots = new ArrayList<>();

    // Default constructor (Required by JPA)
    public Floor() {}

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    // ---------------- Getters & Setters ----------------

    public Long getId() {
        return id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    // ---------------- Helper Methods (Professional Practice) ----------------

    public void addParkingSpot(ParkingSpot spot) {
        parkingSpots.add(spot);
        spot.setFloor(this);
    }

    public void removeParkingSpot(ParkingSpot spot) {
        parkingSpots.remove(spot);
        spot.setFloor(null);
    }
}