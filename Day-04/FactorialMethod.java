import java.util.Scanner;
public class FactorialMethod {
    static long factorial(int n) {
       long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        if(num < 0|| num > 20) {
            System.out.println("Enter a number between 0 and 20.");
        } else {
            System.out.println("Factorial of " + num + " is: " + factorial(num));
        }
        scanner.close();
    }
}
