abstract class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    abstract void displayDetails();
}

class Car extends Vehicle {
    Car(String brand, int speed) {
        super(brand, speed);
    }
    void displayDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Bike extends Vehicle {
    Bike(String brand, int speed) {
        super(brand, speed);
    }
    void displayDetails() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Truck extends Vehicle {
    Truck(String brand, int speed) {
        super(brand, speed);
    }



    void displayDetails() {
        System.out.println("Truck Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle v;

        v = new Car("Tata", 120);
        v.displayDetails();

        v = new Bike("Honda", 80);
        v.displayDetails();

        v = new Truck("Ashok Leyland", 60);
        v.displayDetails();
    }
}
