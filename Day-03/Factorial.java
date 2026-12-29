import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        long factorial = 1;
        if(n < 0 || n > 20) {
            System.out.println("Invalid input.");
        } else {
            for (int i = 1; i <= n; i++) {
                factorial *= i;
                 System.out.println("Factorial :" + factorial);
            }
        }
        
        scanner.close();
    }
}