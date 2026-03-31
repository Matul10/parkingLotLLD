package com.example.ParkingLot.Strategy.Pricing;

import com.example.ParkingLot.enums.VehicleType;

import java.time.LocalDateTime;

public interface PricingStrategy {
    double calculate(VehicleType type, LocalDateTime entryTime, LocalDateTime exitTime);
}
