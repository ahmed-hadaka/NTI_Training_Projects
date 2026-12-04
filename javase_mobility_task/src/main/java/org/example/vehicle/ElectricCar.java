package org.example.vehicle;

public class ElectricCar extends Vehicle{

    public ElectricCar(int id, AvailabilityStatus availabilityStatus,
                       double batteryLevel, double unlockFees,double rate, VehicleType vehicleType) {
        super(id,availabilityStatus,batteryLevel,unlockFees,rate,vehicleType);
    }

    public boolean isReady(){
        if (this.getEnergyLevel() < 10.0 || this.getAvailableStatus().equals(AvailabilityStatus.Not_Available)){
            return false;
        }
        return true;
    }
}
