import java.util.Scanner;

class Vehicle {
    String vehicleNumber;
    String brand;
    int rentPerDay;

    Vehicle(String vehicleNumber, String brand, int rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    int calculateRent(int days) {
        return rentPerDay * days;
    }

    void display() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {

    Car(String vehicleNumber, String brand, int rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    @Override
    int calculateRent(int days) {
        return rentPerDay * days + 500;   // Extra charge for car
    }
}

class Bike extends Vehicle {

    Bike(String vehicleNumber, String brand, int rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    @Override
    int calculateRent(int days) {
        return rentPerDay * days;   // Normal bike rent
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vehicles: ");
        int n = sc.nextInt();

        Vehicle[] vehicles = new Vehicle[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nVehicle " + (i + 1));

            System.out.print("Enter vehicle type (Car/Bike): ");
            String type = sc.next();

            System.out.print("Enter vehicle number: ");
            String number = sc.next();

            System.out.print("Enter brand: ");
            String brand = sc.next();

            System.out.print("Enter rent per day: ");
            int rent = sc.nextInt();

            if (type.equalsIgnoreCase("Car")) {
                vehicles[i] = new Car(number, brand, rent);
            } else if (type.equalsIgnoreCase("Bike")) {
                vehicles[i] = new Bike(number, brand, rent);
            } else {
                System.out.println("Invalid vehicle type!");
                i--; // Retry this vehicle
            }
        }

        System.out.print("\nEnter number of rental days: ");
        int days = sc.nextInt();

        System.out.println("\n----- Rental Details -----");

        for (Vehicle v : vehicles) {

            v.display();

            // Runtime Polymorphism
            System.out.println("Total Rent for " + days +
                    " days: " + v.calculateRent(days));

            System.out.println("------------------------");
        }

        sc.close();
    }
}
