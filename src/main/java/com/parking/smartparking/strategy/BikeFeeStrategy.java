package com.parking.smartparking.strategy;

import org.springframework.stereotype.Component;

@Component
public class BikeFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(long hours) {
        return hours * 10;
    }
}
