package com.example.ParkingLot.service;

import com.example.ParkingLot.Factory.Payment.PaymentStrategyFactory;
import com.example.ParkingLot.Factory.Pricing.PricingStrategyFactory;
import com.example.ParkingLot.Strategy.Payment.PaymentContext;
import com.example.ParkingLot.Strategy.Pricing.PricingContext;
import com.example.ParkingLot.Strategy.Pricing.PricingStrategy;
import com.example.ParkingLot.enums.PaymentType;
import com.example.ParkingLot.enums.PricingType;
import com.example.ParkingLot.model.ParkingFloor;
import com.example.ParkingLot.model.ParkingSpot;
import com.example.ParkingLot.model.Ticket;
import com.example.ParkingLot.model.Vehicle;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


public class ParkingLot {
    private static ParkingLot plotInstance = new ParkingLot();
    private Map<Integer, ParkingFloor> floors = new HashMap<>();
    @Setter
    private PricingStrategy strategy;


    //constructor
    private ParkingLot(){
        this.strategy = PricingStrategyFactory.get(PricingType.TIME);
    };
    public static ParkingLot getInstance(){
        return plotInstance;
    }




    //methods
    public void addFloor(ParkingFloor floor){
        this.floors.put(floor.getFloorId(), floor);
    }

    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entryTime){

        for(ParkingFloor floor : floors.values()){
            ParkingSpot spot = floor.findAvailableSpotAndOccupy(vehicle);
            if(spot != null){
                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = Ticket.builder()
                        .entryTime(entryTime)
                        .vehicle(vehicle)
                        .spot(spot)
                        .id(ticketId)
                        .build();
                System.out.println("Vehicle parked. Ticket : "+ticketId);
                return ticket;
            }
        }
        System.out.println("No free spot available!! ");
        return null;
    }

    public void unparkVehicle(Ticket ticket, PaymentType paymentType){

        if(ticket == null){
            System.out.println("ticket unavailable !!");
            return;
        }

        //generate fee and process it
        PricingContext feeCalculator = new PricingContext(strategy);
        double fee = feeCalculator.calculateFee(ticket.getVehicle().getType(),ticket.getEntryTime().minusHours(2), LocalDateTime.now());
        PaymentContext paymentProcesser = new PaymentContext();
        paymentProcesser.setStrategy(PaymentStrategyFactory.get(paymentType));
        paymentProcesser.pay(fee);

        //mark spot as unoccupied
        ParkingSpot occupiedSpot = ticket.getSpot();
        occupiedSpot.vacat();
        System.out.println("spot: "+ticket.getSpot().getSpotId()+" on floor: "+ticket.getSpot().getFloorId()+" is now vacat");

    }
}
