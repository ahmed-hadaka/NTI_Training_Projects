package org.example.trip;

import org.example.payment.PaymentMethod;

import java.time.LocalDateTime;

public class Trip {
    TripStatus tripStatus;
    LocalDateTime startTime;
    LocalDateTime endTime;
    double cost;

    public Trip(TripStatus tripStatus, LocalDateTime startTime, LocalDateTime endTime, double cost){
        this.tripStatus = tripStatus;
        this.startTime = startTime;
        this.endTime = endTime;
        this.cost = cost;
    }

    public void pay(PaymentMethod paymentMethod) {
        paymentMethod.pay(this.cost);
        tripStatus = TripStatus.COMPLETED;
    }

    public void printReceipt(){
        IO.println("trip state: "+this.tripStatus.toString()+"\n starts at: "+this.startTime.toString()+"\n ends at: "+this.endTime.toString()+"\n cost: "+cost);
    }

}
