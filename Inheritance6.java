
class Institution {
    String name, location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {

        super(name, location);

        this.university = university;
        this.departments = departments;

        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
        super.cleanup();
    }
}

class Department extends College {
    String deptName, hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
        super.cleanup();
    }
}

public class Inheritance6 {
    public static void main(String[] args) {

        Department d = new Department(
            "Hindusthan College",
            "Coimbatore",
            "Anna University",
            8,
            "AIML",
            "Arul Sir"
        );

        System.out.println("Department: " + d.deptName);

        // Manually demonstrate reverse cleanup order
        d.cleanup();
    }
}
