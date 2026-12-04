package org.example.vehicle;

public class EconomyCar extends Vehicle{

    public EconomyCar(int id, AvailabilityStatus availabilityStatus,
                      double fuelLevel, double unlockFees, double rate, VehicleType vehicleType){
        super(id,availabilityStatus,fuelLevel,unlockFees,rate, vehicleType);
    }

    public boolean isReady(){
        if (this.getEnergyLevel() < 10.0 || this.getAvailableStatus().equals(AvailabilityStatus.Not_Available)){
            return false;
        }
        return true;
    }

}
