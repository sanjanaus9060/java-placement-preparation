import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("------Calculator------\n 1.addition\n 2.substraction\n 3.multiplication\n 4.division\n 5.modulus\n enter your choice:");
        int choice=sc.nextInt();
        System.out.println("Enter first number:");
        double num1=sc.nextDouble();
        System.out.println("Enter second number:");
        double num2=sc.nextDouble();
        
        switch(choice){
            case 1:
                 System.out.println("Result:"+(num1+num2));
                 break;
             case 2:
                 System.out.println("Result:"+(num1-num2));
                 break;
            case 3:
                 System.out.println("Result:"+(num1*num2));
                 break;
            case 4:
                 System.out.println("Result:"+(num1/num2));
                 break;
            case 5:
                 System.out.println("Result:"+(num1%num2));
                 break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
    
}
