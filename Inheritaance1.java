class Employee {
    int id;
    String name;
    double salary;

    Employee() {
    }

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }
}

class Manager extends Employee {
    double bonus;
    int teamSize;

    Manager() {
    }

    Manager(int i, String n, double s, double b, int t) {
        super(i, n, s);
        bonus = b;
        teamSize = t;
    }    

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus + "%");
        System.out.println("Team Size: " + teamSize);

        double total = salary + (salary * bonus / 100);

        System.out.println("Total Salary: " + total);
    }
}

public class Inheritaance1 {
    public static void main(String[] args) {

        Manager m1 = new Manager(101, "Balaji", 20000, 10, 5);
        Manager m2 = new Manager();

        System.out.println("Manager 1");
        m1.display();

        System.out.println("\nManager 2");
        m2.display();
    }
}