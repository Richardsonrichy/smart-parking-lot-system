package com.parking.smartparking.repository;

import com.parking.smartparking.model.ParkingSpot;
import com.parking.smartparking.model.VehicleType;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {

    // 🔐 Floor-aware allocation with DB-level locking
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<ParkingSpot>
    findFirstByVehicleTypeAndOccupiedFalseOrderByFloor_FloorNumberAsc(
            VehicleType vehicleType);

    // For availability API
    long countByVehicleTypeAndOccupiedFalse(VehicleType vehicleType);
}