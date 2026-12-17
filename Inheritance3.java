
class Vehicle {
    String regNo, brand;
    double rent;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle Constructor");
        regNo = "Not Assigned";
        brand = "Unknown";
        rent = 0;
    }

    // Parameterized constructor
    Vehicle(String r, String b, double p) {
        System.out.println("Vehicle Constructor");
        regNo = r;
        brand = b;
        rent = p;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car Constructor");
        seats = 5;
        ac = false;
    }

    // Parameterized constructor
    Car(String r, String b, double p, int s, boolean a) {
        super(r, b, p);
        System.out.println("Car Constructor");
        seats = s;
        ac = a;
    }

    // Copy constructor
    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor");
        seats = c.seats;
        ac = c.ac;
    }

    // Rent calculation
    void calculateRent(int n) {
        double total = rent * n;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        System.out.println("Total Rent: " + total);
    }

    void display() {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Inheritance3 {
    public static void main(String[] args) {

        // Fully specified car
        Car c1 = new Car("TN38AB1234",
                         "Toyota", 2000, 5, true);

        c1.display();
        c1.calculateRent(3);

        System.out.println("---------------");

        // Placeholder car
        Car c2 = new Car();
        c2.display();

        System.out.println("---------------");

        // Copy existing car
        Car c3 = new Car(c1);
        c3.display();
    }
}
