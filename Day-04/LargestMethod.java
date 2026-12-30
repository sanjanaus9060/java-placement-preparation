import java.util.Scanner;

public class LargestMethod {
    static int findLargest(int a, int b, int c) {
        if(a >= b && a >= c) {
            return a;
        } else if(b >= a && b >= c) {
            return b;
        } else {
            return c;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int largest = findLargest(a, b, c);
        System.out.println("The largest number is: " + largest);
        sc.close();
    }
}
