import java.util.Scanner;

class Rectangle1 {

    double length, breadth;

    // Default constructor
    Rectangle1() {
        length = 0;
        breadth = 0;
    }

    // Parameterized constructor
    Rectangle1(double l, double b) {
        length = l;
        breadth = b;
    }

    // Method to calculate and display area
    void area() {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object using default constructor
        Rectangle1 r1 = new Rectangle1();
        System.out.println("Using Default Constructor:");
        r1.area();

        // User input
        System.out.print("\nEnter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        // Object using parameterized constructor
        Rectangle r2 = new Rectangle(l, b);
        System.out.println("Using Parameterized Constructor:");
        r2.area();

        sc.close();
    }
}
