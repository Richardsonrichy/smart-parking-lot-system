package com.parking.smartparking.config;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import com.parking.smartparking.model.*;
import com.parking.smartparking.repository.*;

@Component
public class DataInitializer {

    private final FloorRepository floorRepository;
    private final ParkingSpotRepository spotRepository;

    public DataInitializer(FloorRepository floorRepository,
                           ParkingSpotRepository spotRepository) {
        this.floorRepository = floorRepository;
        this.spotRepository = spotRepository;
    }

    @PostConstruct
    public void init() {

        // Create Floors
        Floor floor1 = floorRepository.save(new Floor(1));
        Floor floor2 = floorRepository.save(new Floor(2));

        // Floor 1 Spots
        spotRepository.save(new ParkingSpot("A1", VehicleType.CAR, floor1));
        spotRepository.save(new ParkingSpot("A2", VehicleType.CAR, floor1));
        spotRepository.save(new ParkingSpot("B1", VehicleType.BIKE, floor1));

        // Floor 2 Spots
        spotRepository.save(new ParkingSpot("C1", VehicleType.CAR, floor2));
        spotRepository.save(new ParkingSpot("T1", VehicleType.TRUCK, floor2));
    }
}