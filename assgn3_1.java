interface FuelEfficient {
    double calculateMileage();
}

abstract class Vehicle {
    String brand;
    double speed;

    Vehicle(String brand, double speed) {
        this.brand = brand;
        this.speed = speed;
    }

    abstract void start();

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + (int)speed + " km/h");
    }
}

class Car extends Vehicle implements FuelEfficient {
    double dist, fuel;

    Car(String brand, double speed, double dist, double fuel) {
        super(brand, speed);
        this.dist = dist;
        this.fuel = fuel;
    }

    public void start() {
        System.out.println("Car Started...");
    }

    public double calculateMileage() {
        return dist / fuel;
    }
}

public class assgn3_1 {
    public static void main(String[] args) {
        Car car = new Car("Honda", 80, 180, 10);
        car.displayInfo();
        car.start();
        System.out.println("Mileage: " + (int)car.calculateMileage() + " km/l");
    }
}
