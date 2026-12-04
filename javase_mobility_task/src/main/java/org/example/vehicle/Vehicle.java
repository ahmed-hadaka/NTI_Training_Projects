package org.example.vehicle;

public abstract class Vehicle {
   private int id;
    private AvailabilityStatus availableStatus;
    private double energyLevel;
    private double unlockFees;
    private double rate;
    private VehicleType vehicleType;

    public Vehicle(int id, AvailabilityStatus availabilityStatus,
                   double energyLevel, double unlockFees,double rate,VehicleType vehicleType){
        this.id = id;
        this.availableStatus = availabilityStatus;
        this.energyLevel = energyLevel;
        this.unlockFees = unlockFees;
        this.rate = rate;
        this.vehicleType = vehicleType;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public abstract boolean isReady();

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        // do some validation
        this.rate = rate;
    }

    public void reduceBatteryBy(double value){
        this.energyLevel = energyLevel - value;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public AvailabilityStatus getAvailableStatus() {
        return availableStatus;
    }

    public void setAvailableStatus(AvailabilityStatus availableStatus) {
        this.availableStatus = availableStatus;
    }

    public double getEnergyLevel() {
        return energyLevel;
    }

    public void setEnergyLevel(double energyLevel) {
        this.energyLevel = energyLevel;
    }

    public double getUnlockFees() {
        return unlockFees;
    }

    public void setUnlockFees(double unlockFees) {
        this.unlockFees = unlockFees;
    }

}
