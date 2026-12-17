
abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        super("Circle");
        radius = r;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double l, double w) {
        super("Rectangle");
        length = l;
        width = w;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double b, double h) {
        super("Triangle");
        base = b;
        height = h;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Inheritance7 {
    public static void main(String[] args) {

        Shape shapes[] = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(5, 4)
        };

        double max = 0;
        String largest = "";

        for (Shape s : shapes) {
            double a = s.area();

            System.out.println(s.name + " Area = " + a);

            if (a > max) {
                max = a;
                largest = s.name;
            }
        }

        System.out.println("Largest Shape = " + largest);
        System.out.println("Largest Area = " + max);
    }
}