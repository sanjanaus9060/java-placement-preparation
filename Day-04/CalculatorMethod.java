import java.util.Scanner;
public class CalculatorMethod {
    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    static double divide(int a, int b) {
        
        return (double) a / b;
    }

    static double modulo(int a, int b) {
       
        return  a % b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int n;
       do{
        System.out.println("-----Calculator 3.0-----\n 1.addition\n 2.subtraction\n 3.multiplication\n 4.division\n 5.modulo\n 6.exit\n Enter your choice:");
         n=sc.nextInt();
        if(n==6){
            System.out.println("Exiting the calculator. Goodbye!");
            break;
        }else if(n<1 || n>6){
            System.out.println("Invalid choice. Please try again.");
            continue;
        }
        

        System.out.println("enter 1st number:");
        int num1 = sc.nextInt();
        System.out.println("enter 2nd number:");
        int num2 = sc.nextInt();

        switch (n) {
            case 1:
                System.out.println("Result: " + add(num1, num2));
                break;
            case 2:
                System.out.println("Result: " + subtract(num1, num2));
                break;
            case 3  :
                System.out.println("Result: " + multiply(num1, num2));
                break;
            case 4:
                if (num2 == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            break;
            }else{
                System.out.println("Result: " + divide(num1, num2));
                break;
            }
            case 5:
                if (num2 == 0) {
            System.out.println("Error: Modulus by zero is not allowed.");
            break;
            }
            else{
                System.out.println("Result: " + modulo(num1, num2));
                break;
            }
            default:
                System.out.println("Invalid operation.");
                break;
        }
    
       }while(n!=6);

        sc.close();
    }
    
}
