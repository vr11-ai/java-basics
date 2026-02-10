import java.util.Scanner;

interface Shape {
    double getArea();
    double getPerimeter();
}

class Circle implements Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }


    public double getArea() { 
        return Math.PI * radius * radius;
    }


    public double getPerimeter() { 
        return 2 * Math.PI * radius;
    }
}

class Rectangle implements Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getArea() { 
        return length * width;
    }
    public double getPerimeter() { 
        return 2 * (length + width);
    }
} 

class Triangle implements Shape {
    double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getArea() { 
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double getPerimeter() { 
        return a + b + c;
    }
}

class implementing_object {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter radius of the circle: ");
        double r = input.nextDouble();
        Shape circle = new Circle(r);

        System.out.print("Enter length of rectangle: ");
        double l = input.nextDouble();
        System.out.print("Enter width of rectangle: ");
        double w = input.nextDouble();
        Shape rectangle = new Rectangle(l, w);

        System.out.print("Enter side A of triangle: ");
        double a = input.nextDouble();
        System.out.print("Enter side B of triangle: ");
        double b = input.nextDouble();
        System.out.print("Enter side C of triangle: ");
        double c = input.nextDouble();
        Shape triangle = new Triangle(a, b, c);

        System.out.println("\n--- Results ---");
        System.out.printf("Circle Area: %.2f\n", circle.getArea());
        System.out.printf("Rectangle Area: %.2f\n", rectangle.getArea());
        System.out.printf("Triangle Area: %.2f\n", triangle.getArea());

        input.close();
    }
}