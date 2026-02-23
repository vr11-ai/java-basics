/* Create a base class Vehicle with attributes speed and fuel. Add a constructor. 
Create subclasses: Car, Bike, Truck. Use method overloading for accelerate() (accelerate with or without specifying gear). 
Use method overriding to provide different mileage calculation logic in each subclass.*/

import java.util.Scanner;
class vehicle{
    int speed;
    int fuel;
    public vehicle(int speed, int fuel) {
        this.speed = speed;
        this.fuel = fuel;
    }
    public void accelerate(double increase) {
        this.speed += increase;
        System.out.println("  -> Accelerated by " + increase + " km/h (No gear specified).");
        System.out.println("  -> Current Speed: " + this.speed + " km/h");
    }
    public void accelerate(double increase, int gear) {
        this.speed += increase * gear; 
        System.out.println("  -> Accelerated by " + (increase * gear) + " km/h (Gear: " + gear + ").");
        System.out.println("  -> Current Speed: " + this.speed + " km/h");
    }
    public double calculateMileage() {
        return 0.0;
    }

}
class car extends vehicle {
    public car(int speed, int fuel) {
        super(speed, fuel);
    }
    
    public double calculateMileage() {
        return this.fuel * 15; 
    
    }

}

class bike extends vehicle {
    public bike(int speed, int fuel) {
        super(speed, fuel);
    }
    public double calculateMileage() {
        return this.fuel * 50; 
    }

}

class truck extends vehicle {
    public truck(int speed, int fuel) {
        super(speed, fuel);
    }
    public double calculateMileage() {
        return this.fuel * 5;
    }

}

public class vehicles{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter vehicle type (car/bike/truck): ");
        String type = input.nextLine().toLowerCase();
        System.out.println("Enter initial speed: ");
        int speed = input.nextInt();
        System.out.println("Enter fuel amount: ");
        int fuel = input.nextInt();
        vehicle myVehicle = null;
        if (type.equals("car")) {
            myVehicle = new car(speed, fuel);
        } else if (type.equals("bike")) {
            myVehicle = new bike(speed, fuel);
        } else if (type.equals("truck")) {
            myVehicle = new truck(speed, fuel);
        }
        if (myVehicle != null) {
            System.out.println("Mileage: " + myVehicle.calculateMileage() + " km");
        }
    }
}
