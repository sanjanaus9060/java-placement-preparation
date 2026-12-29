import java.util.Scanner;
public class AdvancedCalculator{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num;

        do{
        System.out.print("-----Calculator 2.0-----");
        System.out.println("\n 1.addition\n 2.substraction\n 3.multiplication\n 4.division\n 5.modulous\n 6.exit\n enter your choice:");
        num=scanner.nextInt();
        if (num == 6) {
    System.out.println("Thank you for using the calculator!");
    break;
}

if (num < 1 || num > 5) {
    System.out.println("Invalid choice.");
    continue;
}
        if (num == 6) {
            break;
        }
        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();
        switch (num) {
            case 1:
              System.out.println("result:"+(num1+num2));
                break;
            case 2:
                System.out.println("result:"+(num1-num2));
                break;
            case 3:
                System.out.println("result:"+(num1*num2));
                break;
            case 4:
                if (num2 == 0) {
                       System.out.println("Cannot divide by zero.");
                } else {
                        System.out.println("Result: " + (num1 / num2));
                }
                break;
            case 5:
                if (num2 == 0) {
                     System.out.println("Cannot calculate modulus by zero.");
                } else {
                     System.out.println("Result: " + (num1 % num2));
                }
                break;  
            default:
                System.out.println("Error: Invalid operator.");
                
            
        }
    
       
    
    }while(num!=6);
    scanner.close();
}
}