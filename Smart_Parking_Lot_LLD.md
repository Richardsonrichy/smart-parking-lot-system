 Smart Parking Lot System
## Low-Level Design (LLD) Document

---

# 1️ System Overview

## 1.1 Objective

Design and implement a scalable backend system for managing a multi-floor smart parking lot. The system handles:

- Vehicle entry and exit
- Automatic parking spot allocation
- Fee calculation
- Real-time availability updates
- Concurrency handling

---

## 1.2 Architecture Overview

Layered Architecture:

Client → Controller → Service → Repository → Database

Architectural Principles:
- Separation of Concerns
- Dependency Injection
- Strategy Pattern
- DTO Pattern
- ACID Transactions
- Concurrency Locking

---

# Functional Requirements

## Parking Spot Allocation
- Allocate based on vehicle type (BIKE, CAR, TRUCK)
- Lowest floor first
- Prevent double booking

## Check-In
- Record entry time
- Create parking ticket
- Mark spot occupied

## Check-Out
- Record exit time
- Calculate fee
- Free parking spot

## Real-Time Availability
- Show available spots per vehicle type

---

# Non-Functional Requirements

- Scalability
- Maintainability
- Clean API contracts
- Data consistency
- Production-grade responses

---

# Data Model

## Floor
- id (PK)
- floor_number

## ParkingSpot
- id (PK)
- spot_number
- vehicle_type
- occupied
- floor_id (FK)
- vehicle_id (FK)

## Vehicle
- id (PK)
- license_number (unique)
- type

## ParkingTicket
- id (PK)
- entry_time
- exit_time
- fee
- vehicle_id (FK)
- parking_spot_id (FK)

---

#  Spot Allocation Algorithm

1. Check if vehicle exists
2. Check if active ticket exists
3. Fetch first available spot ordered by floor
4. Apply pessimistic lock
5. Mark occupied
6. Create ticket

Repository method used:

findFirstByVehicleTypeAndOccupiedFalseOrderByFloor_FloorNumberAsc()

---

#  Fee Calculation Design (Strategy Pattern)

FeeStrategy (interface)
- CarFeeStrategy
- BikeFeeStrategy
- TruckFeeStrategy

Example:

FeeStrategy strategy = feeStrategyFactory.getStrategy(vehicle.getType());
double fee = strategy.calculateFee(hours);

Benefits:
- Open/Closed Principle
- Extensible pricing
- Clean separation

---

#  Concurrency Handling

Problem:
Multiple vehicles may attempt to allocate same spot.

Solution:

@Lock(LockModeType.PESSIMISTIC_WRITE)

Ensures:
- No double booking
- Safe transactions

---

#  Transaction Management

@Transactional ensures:
- Atomic operations
- Rollback on failure
- Data consistency

---

#  API Endpoints

POST /parking/checkin

Request:
{
"licenseNumber": "TN01AB1234",
"type": "CAR"
}

POST /parking/checkout/{licenseNumber}

GET /parking/availability

GET /parking/active

---

# Validation & Error Handling

Validation:
- @NotBlank
- @NotNull
- @Valid

Global exception handling using:
@RestControllerAdvice

Standard response format:
{
"status": "SUCCESS / ERROR",
"message": "Description",
"data": {}
}

---

#  System Strengths

✔ Multi-floor support  
✔ Automatic allocation  
✔ Strategy-based pricing  
✔ Concurrency safe  
✔ Clean layered architecture  
✔ DTO separation  
✔ Transaction managed

---

#  Future Enhancements

- Redis caching
- Payment gateway integration
- Admin dashboard
- Dynamic pricing configuration
- Authentication & Authorization

---

#  Conclusion

The Smart Parking Lot System is a scalable, extensible, production-ready backend built using:

- Spring Boot
- JPA / Hibernate
- REST APIs
- Strategy Pattern
- Transaction Management
- Concurrency Locking

The system ensures efficient allocation, secure transactions, and clean API design.
