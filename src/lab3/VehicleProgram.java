package lab3;

import java.util.ArrayList;
import java.util.Random;

public class VehicleProgram {

    public static void main(String[] args) {

        // Create a list of vehicles
        ArrayList<Vehicle> vehicles = new ArrayList<>();

        // Starting speed is 0; vehicles use lanes 1, 2, and 3
        vehicles.add(new Vehicle(0, 1));
        vehicles.add(new Vehicle(0, 2));
        vehicles.add(new Vehicle(0, 3));

        Random rand = new Random();
        boolean raceFinished = false;

        // Continue racing until one vehicle reaches 1000
        while (!raceFinished) {

            for (Vehicle vehicle : vehicles) {

                // Random number from 1 to 10
                int amount = rand.nextInt(10) + 1;

                vehicle.accelerate(amount);

                // Display progress
                System.out.println(vehicle.getDetails());

                // Check whether this vehicle has won
                if (vehicle.getDistanceTravelled() >= 1000) {
                    raceFinished = true;
                    System.out.println("This vehicle has won!");
                    break;
                }
            }
        }

        System.out.println("Vehicles created: "
                + Vehicle.getCount());
    }
}