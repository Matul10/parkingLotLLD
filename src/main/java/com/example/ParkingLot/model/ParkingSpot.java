package com.example.ParkingLot.model;

import com.example.ParkingLot.enums.VehicleType;
import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
public class ParkingSpot {
    private static int spotNum;
    private final int spotId;
    private final VehicleType vehicleType;
    private AtomicBoolean occupied;
    private final int floorId;

    public ParkingSpot(VehicleType vehicleType, int floorId, int spotNum){
        this.vehicleType = vehicleType;
        this.spotId = spotNum;
        this.occupied = new AtomicBoolean();
        this.floorId = floorId;
    }

    public boolean occupy(){
        return this.occupied.compareAndSet(false,true);
    }
    public void vacat(){
        this.occupied.compareAndSet(true,false);
    }
    public boolean isOccupied(){
        return occupied.get();
    }
}
