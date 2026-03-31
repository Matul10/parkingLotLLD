package com.example.ParkingLot.model;

import com.example.ParkingLot.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Vehicle {
    private String number;
    private VehicleType type;
}
