package com.parking.smartparking.service;

import com.parking.smartparking.dto.ActiveParkingResponse;
import com.parking.smartparking.model.*;
import com.parking.smartparking.repository.*;
import com.parking.smartparking.strategy.FeeStrategy;
import com.parking.smartparking.strategy.FeeStrategyFactory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ParkingService {

    private final VehicleRepository vehicleRepository;
    private final ParkingSpotRepository parkingSpotRepository;
    private final ParkingTicketRepository parkingTicketRepository;
    private final FeeStrategyFactory feeStrategyFactory;

    public ParkingService(VehicleRepository vehicleRepository,
                          ParkingSpotRepository parkingSpotRepository,
                          ParkingTicketRepository parkingTicketRepository,
                          FeeStrategyFactory feeStrategyFactory) {

        this.vehicleRepository = vehicleRepository;
        this.parkingSpotRepository = parkingSpotRepository;
        this.parkingTicketRepository = parkingTicketRepository;
        this.feeStrategyFactory = feeStrategyFactory;
    }

    // =====================================
    // CHECK-IN
    // =====================================
    @Transactional
    public String checkIn(Vehicle vehicle) {

        Optional<Vehicle> existingVehicle =
                vehicleRepository.findByLicenseNumber(vehicle.getLicenseNumber());

        if (existingVehicle.isPresent()) {

            Optional<ParkingTicket> activeTicket =
                    parkingTicketRepository
                            .findByVehicleAndExitTimeIsNull(existingVehicle.get());

            if (activeTicket.isPresent()) {
                throw new IllegalStateException(
                        "Vehicle already parked: " + vehicle.getLicenseNumber());
            }

            vehicle = existingVehicle.get();
        }

        Optional<ParkingSpot> optionalSpot =
                parkingSpotRepository
                        .findFirstByVehicleTypeAndOccupiedFalseOrderByFloor_FloorNumberAsc(
                                vehicle.getType());

        if (optionalSpot.isEmpty()) {
            throw new IllegalStateException(
                    "No parking spot available for type: " + vehicle.getType());
        }

        ParkingSpot spot = optionalSpot.get();

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        spot.setOccupied(true);
        spot.setVehicle(savedVehicle);
        parkingSpotRepository.save(spot);

        ParkingTicket ticket = new ParkingTicket(savedVehicle, spot);
        parkingTicketRepository.save(ticket);

        return "Vehicle parked at spot: " + spot.getSpotNumber()
                + " (Floor " + spot.getFloor().getFloorNumber() + ")";
    }

    // =====================================
    // CHECK-OUT
    // =====================================
    @Transactional
    public String checkOut(String licenseNumber) {

        Vehicle vehicle = vehicleRepository
                .findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new IllegalStateException("Vehicle not found"));

        ParkingTicket ticket = parkingTicketRepository
                .findByVehicleAndExitTimeIsNull(vehicle)
                .orElseThrow(() -> new IllegalStateException("Vehicle is not parked"));

        ticket.setExitTime(LocalDateTime.now());

        long hours = Duration
                .between(ticket.getEntryTime(), ticket.getExitTime())
                .toHours();

        if (hours == 0) hours = 1;

        // 🔥 Strategy Pattern used here
        FeeStrategy strategy = feeStrategyFactory.getStrategy(vehicle.getType());
        double fee = strategy.calculateFee(hours);

        ticket.setFee(fee);

        ParkingSpot spot = ticket.getParkingSpot();
        spot.setOccupied(false);
        spot.setVehicle(null);
        parkingSpotRepository.save(spot);

        return "Checkout successful. Fee: ₹" + fee;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Map<VehicleType, Long> getAvailability() {

        Map<VehicleType, Long> availability = new HashMap<>();

        for (VehicleType type : VehicleType.values()) {
            long count = parkingSpotRepository
                    .countByVehicleTypeAndOccupiedFalse(type);
            availability.put(type, count);
        }

        return availability;
    }

    public List<ActiveParkingResponse> getActiveParkings() {

        return parkingTicketRepository
                .findByExitTimeIsNull()
                .stream()
                .map(ticket -> new ActiveParkingResponse(
                        ticket.getVehicle().getLicenseNumber(),
                        ticket.getVehicle().getType().name(),
                        ticket.getParkingSpot().getSpotNumber(),
                        ticket.getParkingSpot().getFloor().getFloorNumber(),
                        ticket.getEntryTime()
                ))
                .toList();
    }
}