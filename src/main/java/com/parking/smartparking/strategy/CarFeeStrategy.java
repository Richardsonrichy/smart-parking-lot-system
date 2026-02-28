package com.parking.smartparking.strategy;

import org.springframework.stereotype.Component;

@Component
public class CarFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(long hours) {
        return hours * 20;
    }
}
