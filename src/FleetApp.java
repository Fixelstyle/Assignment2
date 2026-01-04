import java.util.ArrayList;
import java.util.Scanner;

// main console application
public class FleetApp {

    // list that stores all vehicles
    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    // scanner for user input
    private Scanner scanner = new Scanner(System.in);

    // program entry logic
    public void run() {

        // controls the menu loop
        boolean running = true;

        while (running) {

            // menu output
            System.out.println("\nFleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            // menu logic
            switch (choice) {
                case 1 -> printVehicles();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> showTotalInsurance();
                case 5 -> showOlderVehicles();
                case 6 -> serviceAll();
                case 7 -> running = false;
                default -> System.out.println("Invalid option!");
            }
        }
    }

    // prints all vehicles
    private void printVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }

        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    // adds a car
    private void addCar() {
        System.out.print("Model: ");
        String model = scanner.next();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Number of doors: ");
        int doors = scanner.nextInt();

        vehicles.add(new Car(model, year, price, doors));
    }

    // adds a bus
    private void addBus() {
        System.out.print("Model: ");
        String model = scanner.next();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Passenger capacity: ");
        int capacity = scanner.nextInt();

        vehicles.add(new Bus(model, year, price, capacity));
    }

    // calculates insurance fees using polymorphism
    private void showTotalInsurance() {
        double total = 0;

        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }

        System.out.println("Total insurance fee: " + total);
    }

    // shows vehicles older than N years
    private void showOlderVehicles() {
        System.out.print("Current year: ");
        int currentYear = scanner.nextInt();
        System.out.print("Older than N years: ");
        int n = scanner.nextInt();

        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
            }
        }
    }

    // calls service method polymorphically
    private void serviceAll() {
        for (Vehicle v : vehicles) {
            v.performService();
        }
    }

    // program start
    public static void main(String[] args) {
        new FleetApp().run();
    }
}