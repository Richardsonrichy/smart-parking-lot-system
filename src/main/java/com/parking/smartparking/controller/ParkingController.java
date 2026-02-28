package com.parking.smartparking.controller;

import com.parking.smartparking.dto.ActiveParkingResponse;
import com.parking.smartparking.dto.ApiResponse;
import com.parking.smartparking.dto.CheckInRequest;
import com.parking.smartparking.model.Vehicle;
import com.parking.smartparking.model.VehicleType;
import com.parking.smartparking.service.ParkingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/checkin")
    public ApiResponse<String> checkIn(@Valid @RequestBody CheckInRequest request) {

        Vehicle vehicle = new Vehicle(
                request.getLicenseNumber(),
                request.getType()
        );

        String result = parkingService.checkIn(vehicle);

        return new ApiResponse<>(
                "SUCCESS",
                "Vehicle parked successfully",
                result
        );
    }

    @GetMapping("/vehicles")
    public List<Vehicle> getAllVehicles() {
        return parkingService.getAllVehicles();
    }

    @PostMapping("/checkout/{licenseNumber}")
    public ApiResponse<String> checkOut(@PathVariable String licenseNumber) {

        String result = parkingService.checkOut(licenseNumber);

        return new ApiResponse<>(
                "SUCCESS",
                "Checkout completed",
                result
        );
    }

    @GetMapping("/availability")
    public Map<VehicleType, Long> availability() {
        return parkingService.getAvailability();
    }

    @GetMapping("/active")
    public List<ActiveParkingResponse> active() {
        return parkingService.getActiveParkings();
    }
}