
abstract class Vehicle {
    protected String brand;
    private int year;
    private Driver driver;

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }
}

class Car extends Vehicle {
    private int doors;
    String fuelType;

    Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors);
        System.out.println("Fuel type: " + fuelType);
    }
}

class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has sidecar: " + hasSidecar);
    }
}

class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity);
        System.out.println("Number of axles: " + numAxles);
    }
}

class Driver {
    private String name;
    private String licenseNumber;

    Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name);
        System.out.println("License: " + licenseNumber);
    }
}

public class Main {
    public static void main(String[] args) {

        Driver driver1 = new Driver("Alex", "A12345");
        Driver driver2 = new Driver("Daniel", "B67890");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle =
                new Motorcycle("Yamaha", 2023, false);
        Truck truck = new Truck("Volvo", 2021, 15.5, 6);

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            System.out.println("\n--------------------");

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            System.out.println("Driver information:");

            if (vehicle.getDriver() != null) {
                vehicle.getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
        }
    }
}
