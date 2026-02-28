package com.parking.smartparking.strategy;

import com.parking.smartparking.model.VehicleType;
import org.springframework.stereotype.Component;

@Component
public class FeeStrategyFactory {

    private final CarFeeStrategy carFeeStrategy;
    private final BikeFeeStrategy bikeFeeStrategy;
    private final TruckFeeStrategy truckFeeStrategy;

    public FeeStrategyFactory(CarFeeStrategy carFeeStrategy,
                              BikeFeeStrategy bikeFeeStrategy,
                              TruckFeeStrategy truckFeeStrategy) {
        this.carFeeStrategy = carFeeStrategy;
        this.bikeFeeStrategy = bikeFeeStrategy;
        this.truckFeeStrategy = truckFeeStrategy;
    }

    public FeeStrategy getStrategy(VehicleType type) {
        return switch (type) {
            case CAR -> carFeeStrategy;
            case BIKE -> bikeFeeStrategy;
            case TRUCK -> truckFeeStrategy;
        };
    }
}
