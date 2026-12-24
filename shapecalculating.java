import java.util.Scanner;
class shape {
    double calculatearea() {
        return 0;
    }
}

class circle extends shape {
    double radius;

    circle(double radius) {
        this.radius = radius;
    }

    double calculatearea() {
        return 3.14 * radius * radius;
    }
}

class rectangle extends shape {
    double length;
    double breadth;

    rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculatearea() {
        return length * breadth;
    }
}

class triangle extends shape {
    double base;
    double height;

    triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    double calculatearea() {
        return 0.5 * base * height;
    }
}

public class shapecalculating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter circle radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter rectangle length: ");
        double l = sc.nextDouble();
        System.out.print("Enter rectangle breadth: ");
        double b = sc.nextDouble();

        System.out.print("Enter triangle base: ");
        double base = sc.nextDouble();
        System.out.print("Enter triangle height: ");
        double height = sc.nextDouble();

        circle c = new circle(r);
        rectangle rect = new rectangle(l, b);
        triangle t = new triangle(base, height);

        double circleArea = c.calculatearea();
        double rectArea = rect.calculatearea();
        double triangleArea = t.calculatearea();

        System.out.println("\n--- Areas ---");
        System.out.println("Circle Area    : " + circleArea);
        System.out.println("Rectangle Area : " + rectArea);
        System.out.println("Triangle Area  : " + triangleArea);

        if (circleArea > rectArea && circleArea > triangleArea) {
            System.out.println("Circle is the largest");
        } else if (rectArea > circleArea && rectArea > triangleArea) {
            System.out.println("Rectangle is the largest");
        } else {
            System.out.println("Triangle is the largest");
        }
        sc.close();
    }
}
