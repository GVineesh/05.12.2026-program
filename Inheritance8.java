
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + (fee * patients);
    }
}

class Nurse extends Staff {
    String shift;
    int ward;

    Nurse(int id, String name, double salary,
          String shift, int ward) {
        super(id, name, salary);
        this.shift = shift;
        this.ward = ward;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 2000;
        else
            return salary;
    }
}

class Technician extends Staff {
    String lab;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int certifications) {
        super(id, name, salary);
        this.lab = lab;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + (certifications * 1000);
    }
}

public class Inheritance8 {
    public static void main(String[] args) {

        Staff staff[] = {
            new Doctor(1, "Arun", 30000, "Heart", 500, 10),
            new Nurse(2, "Priya", 20000, "Night", 5),
            new Technician(3, "Kumar", 25000, "Blood Lab", 2)
        };

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staff) {
            s.display();
            System.out.println("----------------");
        }
    }
}
