package lab3;

public class Vehicle {

    // Each vehicle has its own values
    private int speed;
    private int lane;
    private int distanceTravelled;
    private RegistrationPlate registrationPlate;

    // Shared by all vehicles
    private static int count = 0;

    // Constructor
    public Vehicle(int speed, int lane) {
        this.speed = speed;
        this.lane = lane;

        registrationPlate =
                RegistrationPlateFactory.getNextRegistrationPlate();

        count++;
    }

    // Increase speed and distance
    public void accelerate(int amount) {
        speed = speed + amount;

        if (speed > 200) {
            speed = 200;
        }

        distanceTravelled =
                distanceTravelled + amount;
    }

    // Reduce speed
    public void brake(int amount) {
        speed = speed - amount;
    }

    // Return vehicle details
    public String getDetails() {
        return "Speed: " + speed
                + ", Lane: " + lane
                + ", Distance: " + distanceTravelled
                + ", Plate: " + registrationPlate.getNumber();
    }

    public int getDistanceTravelled() {
        return distanceTravelled;
    }

    public static int getCount() {
        return count;
    }
}