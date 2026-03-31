package com.example.ParkingLot.Strategy.Payment;

public class CashPayment implements PaymentStrategy{
    @Override
    public void makePayment(double fee) {
        System.out.println("Made payment of amount :" + fee + " with Cash");
    }
}
