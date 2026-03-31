package com.example.ParkingLot.Strategy.Pricing;

import com.example.ParkingLot.enums.VehicleType;

import java.time.LocalDateTime;

public class PricingContext {
    private PricingStrategy strategy;
    public PricingContext(PricingStrategy strategy){
        this.strategy = strategy;
    }

    public void setStrategy(PricingStrategy strategy){
        this.strategy = strategy;
    }

    public double calculateFee(VehicleType type, LocalDateTime entryTime, LocalDateTime exitTime){
       return strategy.calculate(type, entryTime, exitTime);
    }
}
