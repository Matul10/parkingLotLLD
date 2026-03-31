package com.example.ParkingLot.Strategy.Pricing;

import com.example.ParkingLot.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class TimeBasedPricing implements PricingStrategy{
    private static final Map<VehicleType, Double> prices = Map.of(
            VehicleType.CAR,20.0,
            VehicleType.BUS,30.0,
            VehicleType.BIKE,10.0
    );
    @Override
    public double calculate(VehicleType type, LocalDateTime entryTime, LocalDateTime exitTime) {
        long duration = Duration.between(entryTime,exitTime).toMinutes();
        long hours = (long)Math.ceil(duration/60.0);

        return prices.get(type) * hours;
    }
}
