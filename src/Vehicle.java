// It's used as a parent class for Car and Bus

public abstract class Vehicle implements Servicable {

    // unique id for each vehicle
    protected int id;

    // static variable shared by ALL vehicle, used to automatically generate ids
    protected static int idGen = 1;

    // common fields for all vehicles
    protected String model;
    protected int year;
    protected double basePrice;

    // constructor used by Car and Bus
    public Vehicle(String model, int year, double basePrice) {

        // assign current idGen value to id and then increase idGen by 1
        this.id = idGen++;

        // use setters to apply validation
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    // getter for id (no setter because id shouldn't change)
    public int getId() {
        return id;
    }

    // getter for model
    public String getModel() {
        return model;
    }

    // setter with validation
    public void setModel(String model) {
        // model must exist and not be empty
        if (model == null || model.isEmpty()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }
        this.model = model;
    }

    // getter for year
    public int getYear() {
        return year;
    }

    // setter with validation
    public void setYear(int year) {
        // prevent unrealistic years
        if (year < 1900 || year > 2100) {
            throw new IllegalArgumentException("Invalid year");
        }
        this.year = year;
    }

    // getter for base price
    public double getBasePrice() {
        return basePrice;
    }

    // setter with validation
    public void setBasePrice(double basePrice) {
        // price must be positive
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Base price must be positive");
        }
        this.basePrice = basePrice;
    }

    // calculates how old the vehicle is
    public int getAge(int currentYear) {
        return currentYear - year;
    }

    // abstract method means no body here
    public abstract double calculateInsuranceFee();

    // converts object to readable text
    public String toString() {
        return "ID: " + id +
                ", Model: " + model +
                ", Year: " + year +
                ", Base Price: " + basePrice;
    }
}