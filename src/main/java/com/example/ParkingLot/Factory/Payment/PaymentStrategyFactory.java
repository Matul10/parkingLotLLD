package com.example.ParkingLot.Factory.Payment;

import com.example.ParkingLot.Strategy.Payment.CardPayment;
import com.example.ParkingLot.Strategy.Payment.CashPayment;
import com.example.ParkingLot.Strategy.Payment.PaymentStrategy;
import com.example.ParkingLot.Strategy.Payment.UPIPayment;
import com.example.ParkingLot.enums.PaymentType;

public class PaymentStrategyFactory {
    public static PaymentStrategy get(PaymentType type){
        return switch (type){
            case UPI -> new UPIPayment();
            case CARD -> new CardPayment();
            case CASH -> new CashPayment();
            default -> throw new IllegalArgumentException("invalid payment type");
        };
    }
}
