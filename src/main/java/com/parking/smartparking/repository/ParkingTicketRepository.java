package com.parking.smartparking.repository;

import com.parking.smartparking.model.ParkingTicket;
import com.parking.smartparking.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    Optional<ParkingTicket> findByVehicleAndExitTimeIsNull(Vehicle vehicle);

    List<ParkingTicket> findByExitTimeIsNull();
}