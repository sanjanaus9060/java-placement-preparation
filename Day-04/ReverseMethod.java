import java.util.Scanner;
public class ReverseMethod {
    static int reverse(int n) {
        int reverse = 0;
       
        
        while (n > 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }
        return reverse;
    
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
       if (num < 0) {
    System.out.println("Invalid input.");
} else {
    System.out.println("Reversed number: " + reverse(num));
}
        scanner.close();
    }
}
