package com.example.ParkingLot;

import com.example.ParkingLot.enums.PaymentType;
import com.example.ParkingLot.enums.VehicleType;
import com.example.ParkingLot.model.ParkingFloor;
import com.example.ParkingLot.model.ParkingSpot;
import com.example.ParkingLot.model.Ticket;
import com.example.ParkingLot.model.Vehicle;
import com.example.ParkingLot.service.ParkingLot;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class ParkingLotApplication {

	public static void main(String[] args) {

        SpringApplication.run(ParkingLotApplication.class, args);
        //create parking lot
        ParkingLot plot = ParkingLot.getInstance();

        //create floor and add spots
        ParkingFloor Floor = new ParkingFloor(1);
        Floor.addSpot(new ParkingSpot(VehicleType.CAR,Floor.getFloorId(),1));
        Floor.addSpot(new ParkingSpot(VehicleType.CAR,Floor.getFloorId(),2));
        Floor.addSpot(new ParkingSpot(VehicleType.BIKE,Floor.getFloorId(),3));
        Floor.addSpot(new ParkingSpot(VehicleType.BUS,Floor.getFloorId(),4));

        //add floor to parking lot
        plot.addFloor(Floor);

        //create vehicles
        Vehicle car1 = new Vehicle("CAR1",VehicleType.CAR);
        Vehicle bike1 = new Vehicle("BIKE1",VehicleType.BIKE);
        Vehicle bike2 = new Vehicle("BIKE2",VehicleType.BIKE);

        System.out.println("---------------------------------------");
        //Park Car1
        System.out.println("parking car: "+car1.getNumber());
        Ticket carTicket = plot.parkVehicle(car1, LocalDateTime.now());

        //Park Bike1
        System.out.println("parking bike1: "+bike1.getNumber());
        Ticket bike1Ticket = plot.parkVehicle(bike1, LocalDateTime.now());
        //Park Bike2
        System.out.println("parking bike2: "+bike2.getNumber());
        Ticket bike2Ticket = plot.parkVehicle(bike2, LocalDateTime.now());

        System.out.println("---------------------------------------");
        //unpark Car1
        plot.unparkVehicle(carTicket, PaymentType.CARD);
        plot.unparkVehicle(bike1Ticket, PaymentType.CASH);
        plot.unparkVehicle(bike2Ticket, PaymentType.UPI);

	}

}
