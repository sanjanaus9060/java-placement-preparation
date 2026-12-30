import java.util.Scanner;
public class PrimeMethod {
    static boolean isPrime(int number) {
    
        for (int i = 2; i <=number/i; i++) {
            if (number % i == 0) {
                return false;
            }
            
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        if (isPrime(num)) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
        scanner.close();
    }
}
