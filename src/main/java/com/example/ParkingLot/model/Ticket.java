package com.example.ParkingLot.model;

import com.example.ParkingLot.enums.VehicleType;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;

@Data
@Builder
public class Ticket {
    private String id;
    private LocalDateTime entryTime;
    private Vehicle vehicle;
    private ParkingSpot spot;

}
