import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        long reverse = 0;
       if(n < 0) {
            System.out.println("Invalid input.");
        } else {
        while (n > 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }
        System.out.println("Reversed number: " + reverse);
    }
        scanner.close();
    }
}
