import java.util.Scanner;
    public class calculator {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter first number: ");
            float num1 = sc.nextFloat();
            System.out.println("Enter second number: ");
            float num2 = sc.nextFloat();

            System.out.println("addition: " + (num1 + num2));
            System.out.println("subtraction: " + (num1 - num2));
            System.out.println("multiplication: " + (num1 * num2)); 
            System.out.println("division: " + (num1 / num2));
            System.out.println("modulus: " + (num1 % num2));

            sc.close();
    
}
}