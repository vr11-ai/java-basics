import java.util.Scanner;

abstract class Shape {
    String name;

    public Shape(String name) {
        this.name = name;
    }

    abstract double calculateArea();
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle extends Shape {
    double base, height;

    public Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    public Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    public Rectangle() {
        super("Rectangle (Overloading Demo)");
    }

    @Override
    double calculateArea() {
        return length * breadth;
    }

    double calculateArea(double side) {
        return side * side;
    }

    double calculateArea(double l, double b) {
        return l * b;
    }
}

public class area_calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Shape Area Calculator ---");
        System.out.println("1. Circle");
        System.out.println("2. Triangle");
        System.out.println("3. Rectangle (Standard Override)");
        System.out.println("4. Rectangle (Method Overloading Demo)");
        System.out.print("Choose a shape: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter radius: ");
                double r = scanner.nextDouble();
                Circle c = new Circle(r);
                System.out.println("Area of Circle: " + c.calculateArea());
                break;

            case 2:
                System.out.print("Enter base: ");
                double b = scanner.nextDouble();
                System.out.print("Enter height: ");
                double h = scanner.nextDouble();
                Triangle t = new Triangle(b, h);
                System.out.println("Area of Triangle: " + t.calculateArea());
                break;

            case 3:
                System.out.print("Enter length: ");
                double len = scanner.nextDouble();
                System.out.print("Enter breadth: ");
                double wid = scanner.nextDouble();
                Rectangle rect = new Rectangle(len, wid);
                // Calls the Overridden method (no arguments)
                System.out.println("Area of Rectangle: " + rect.calculateArea());
                break;

            case 4:
                Rectangle dummyRect = new Rectangle();
                System.out.println("--- Overloading Demo ---");
                System.out.println("A. Square (1 argument)");
                System.out.println("B. Rectangle (2 arguments)");
                System.out.print("Select type (1 or 2): ");
                int subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    System.out.print("Enter side: ");
                    double side = scanner.nextDouble();
                    // Calls Overloaded method with 1 argument
                    System.out.println("Square Area: " + dummyRect.calculateArea(side));
                } else {
                    System.out.print("Enter length: ");
                    double l = scanner.nextDouble();
                    System.out.print("Enter breadth: ");
                    double br = scanner.nextDouble();
                    // Calls Overloaded method with 2 arguments
                    System.out.println("Rectangle Area: " + dummyRect.calculateArea(l, br));
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }
        scanner.close();
    }
}