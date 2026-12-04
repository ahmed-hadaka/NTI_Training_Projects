package org.example;

import org.example.vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class FilterUtility {

    public static List<Vehicle> filter(List<Vehicle> vehicles){
        List<Vehicle> readyVehicle = new ArrayList<>();
        for(Vehicle vehicle : vehicles){
            if(vehicle.isReady())
                readyVehicle.add(vehicle);
        }
        return readyVehicle;
    }



}
