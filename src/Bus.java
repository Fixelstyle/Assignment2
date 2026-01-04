// bus is a specific type of vehicle
public class Bus extends Vehicle {

    // bus-specific field
    private int passengerCapacity;

    // constructor
    public Bus(String model, int year, double basePrice, int passengerCapacity) {

        // call parent constructor
        super(model, year, basePrice);

        this.passengerCapacity = passengerCapacity;
    }

    // getter
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    // bus insurance calculation, 8% of the price
    public double calculateInsuranceFee() {
        return basePrice * 0.08;
    }

    // bus service behavior
    public void performService() {
        System.out.println("Bus " + model + " is being serviced.");
    }

    // bus service interval
    public int getServiceIntervalKm() {
        return 20000;
    }

    // print bus information
    public String toString() {
        return "Bus -> " + super.toString() +
                ", Capacity: " + passengerCapacity;
    }
}