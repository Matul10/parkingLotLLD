package com.example.ParkingLot.Factory.Pricing;

import com.example.ParkingLot.Strategy.Pricing.PricingStrategy;
import com.example.ParkingLot.Strategy.Pricing.TimeBasedPricing;
import com.example.ParkingLot.enums.PricingType;

public class PricingStrategyFactory {
    public static PricingStrategy get(PricingType type){
        return switch (type){
            case TIME -> new TimeBasedPricing();
        };
    }
}
