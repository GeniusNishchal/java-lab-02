import java.util.Scanner;

class Rectangle {

    double length, breadth;

    // Constructor to initialize length and breadth
    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    // Method to calculate and display area
    void area() {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    // Method to calculate and display perimeter
    void perimeter() {
        System.out.println("Perimeter of Rectangle = " + (2 * (length + breadth)));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        // Create object using constructor
        Rectangle r = new Rectangle(l, b);

        // Display results
        r.area();
        r.perimeter();

        sc.close();
    }
}
