package com.example.ParkingLot.model;

import com.example.ParkingLot.service.ParkingLot;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ParkingFloor {
    private static int floorNumber;
    private final int floorId;
    private final Map<Integer,ParkingSpot> spots = new HashMap<>();

    public ParkingFloor(int floorNumber){
        this.floorId = floorNumber;
    }

    public ParkingSpot findAvailableSpotAndOccupy(Vehicle vehicle){
        for(ParkingSpot spot : spots.values()){
            if(spot.getVehicleType() == vehicle.getType() && spot.occupy()){
                return spot;
            }
        }
        return null;
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(),spot);
    }
}
