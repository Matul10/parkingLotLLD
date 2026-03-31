package com.example.ParkingLot.Strategy.Payment;

public class PaymentContext {
    private PaymentStrategy strategy;
    public void setStrategy(PaymentStrategy strategy){
        this.strategy =  strategy;
    }

    public void pay(double fee){
        strategy.makePayment(fee);
    }
}
