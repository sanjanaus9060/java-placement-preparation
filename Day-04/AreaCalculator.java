import java.util.Scanner;

public class AreaCalculator {
    static int Area(int side) {
        return side * side;
    }

    static int Area(int length, int width) {
        return length*width;
    }

    static double Area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the shape for which you want to calculate the area:");
        System.out.println("1. square");
        System.out.println("2. Rectangle");
        System.out.println("3. Circle");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter the side of square:");
               int side=sc.nextInt();
                System.out.println("The area of the square is: " + Area(side));
                break;
            case 2:
                System.out.println("Enter the length and width of the rectangle:");
                 int length = sc.nextInt();
                 int width = sc.nextInt();
                System.out.println("The area of the rectangle is: " + Area(length, width));
                break;
            case 3:
                System.out.println("Enter the radius of the circle:");
                double radius = sc.nextDouble();
                System.out.println("The area of the circle is: " + Area(radius));
                break;
            default:
                System.out.println("Invalid choice!");
        }
        sc.close();
    }
}
