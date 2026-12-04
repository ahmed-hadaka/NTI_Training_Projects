package org.example;

import org.example.datastore.DataStore;
import org.example.payment.CreditCard;
import org.example.payment.PaymentType;
import org.example.payment.PaymentMethod;
import org.example.payment.Wallet;
import org.example.trip.Trip;
import org.example.trip.TripStatus;
import org.example.vehicle.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class Main {
    void main() {
    /*
    * 1. Fleet Setup: Create a DataStore<String, Vehicle> and register several
Economy Cars and Electric Scooters.*/
        DataStore<Integer, Vehicle> vehicleDataStore = new DataStore<>();
        DataStore<Integer, Trip> tripDataStore = new DataStore<>();
        DataStore<Integer, PaymentMethod> paymentMethodDataStore = new DataStore<>();

        Vehicle economyCar1 = new EconomyCar(1, AvailabilityStatus.Available,
                60.0, 2.0, 5.0, VehicleType.ECONOMY);
        Vehicle economyCar2 = new EconomyCar(2, AvailabilityStatus.Available,
                9.0, 2.0, 6.0,VehicleType.ECONOMY);
        Vehicle electricCar1 = new ElectricCar(1, AvailabilityStatus.Available,
                90.0, 1.0, 4.0,VehicleType.ELECTRIC);
        Vehicle electricCar2 = new EconomyCar(2, AvailabilityStatus.Available,
                18.0, 1.0, 6.0,VehicleType.ELECTRIC);

        vehicleDataStore.add(1, economyCar1);
        vehicleDataStore.add(2, economyCar2);
        vehicleDataStore.add(3, electricCar1);
        vehicleDataStore.add(4, electricCar2);

        PaymentMethod wallet = new Wallet("1232242424", 800, PaymentType.WALLET);
        PaymentMethod creditCard = new CreditCard("34222424242424", 800, PaymentType.CREDIT_CARD);

        paymentMethodDataStore.add(1, wallet);
        paymentMethodDataStore.add(2, creditCard);



    /*
2. Successful Ride: Dispatch an available Economy Car for a 12 km / 20 min
ride, complete it, pay via Wallet, save it in a DataStore<String, Trip> , and
print a receipt showing the duration and fare.*/

        List<Vehicle> readyVehicles = FilterUtility.filter(vehicleDataStore.ValuesToList());

        Optional<Vehicle> optionalEconomyCar = readyVehicles.stream().filter(vehicle -> vehicle.getVehicleType().equals(VehicleType.ECONOMY)).findFirst();

        if(optionalEconomyCar.isEmpty())
            throw new RuntimeException("No Economy cars available!");

        Vehicle economyCar = optionalEconomyCar.get();

//        IO.println(economyCar.getAvailableStatus().toString());


        Trip trip = new Trip(TripStatus.REQUESTED, LocalDateTime.now(), LocalDateTime.now().plusMinutes(20),economyCar.getRate()*20);
        economyCar.setAvailableStatus(AvailabilityStatus.Not_Available);
//        IO.println(vehicleDataStore.get(economyCar.getId()).getAvailableStatus());

        try{
            trip.pay(paymentMethodDataStore.get(1));
        }catch (RuntimeException e){
            IO.println("No payment methods with this id!");
        }

        economyCar.reduceBatteryBy(30.0);
        economyCar.setAvailableStatus(AvailabilityStatus.Available);

//        IO.println(vehicleDataStore.get(economyCar.getId()).getAvailableStatus());

        try{
            tripDataStore.add(1, trip);
        }catch (RuntimeException e){
            IO.println(e.getMessage()+ " Duplicated trip's id!");
        }

        trip.printReceipt();
/*
3. Low Battery Rejection: Try to dispatch a Scooter at 15% battery and
catch/print your custom error.*/

    // already done in the filter utility

/*
4. Declined Payment: Try to pay for a ride using a Credit Card whose limit is lower
than the fare, and handle the failure cleanly.

    // already done inside the pay method in trip


5. Safe Trip Lookup: Look up one valid trip ID and one fake trip ID from your trip
store using Optional without crashing.
* */

        try{
            tripDataStore.get(1);
            tripDataStore.get(7); // should throw exception
        }catch (RuntimeException e){
            IO.println(e.getMessage()+ " No trips with entered id");
        }

    }
}
