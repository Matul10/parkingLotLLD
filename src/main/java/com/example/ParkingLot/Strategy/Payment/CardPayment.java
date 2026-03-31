package com.example.ParkingLot.Strategy.Payment;

public class CardPayment implements PaymentStrategy {
    @Override
    public void makePayment(double fee) {
        System.out.println("Made payment of amount :" + fee + " with Card");
    }
}
