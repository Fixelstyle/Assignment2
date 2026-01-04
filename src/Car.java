// car is a specific type of Vehicle
public class Car extends Vehicle {

    // car-specific field
    private int numberOfDoors;

    // constructor for car
    public Car(String model, int year, double basePrice, int numberOfDoors) {

        // call vehicle constructor first
        super(model, year, basePrice);

        // set number of doors
        this.numberOfDoors = numberOfDoors;
    }

    // getter
    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    // car insurance calculation, 5% of base price
    public double calculateInsuranceFee() {
        return basePrice * 0.05;
    }

    // car service behavior
    public void performService() {
        System.out.println("Car " + model + " is being serviced.");
    }

    // car service interval

    public int getServiceIntervalKm() {
        return 10000;
    }

    // print car information

    public String toString() {
        return "Car -> " + super.toString() +
                ", Doors: " + numberOfDoors;
    }
}