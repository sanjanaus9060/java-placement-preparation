import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        int sum = 0;
        if(n < 0) {
            System.out.println("Invalid input.");
        } else {
            while (n > 0) {
                int digit = n % 10;
                sum += digit;
                n = n / 10;
            }
            System.out.println("Sum of digits: " + sum);
        }
        scanner.close();
    }
    
}
