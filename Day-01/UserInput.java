
import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("enter Branch name :");
        String BranchName=sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
         
         System.out.print("Enter your cgpa: ");
         double cgpa = sc.nextDouble();

         System.out.print("Enter your graduation year: ");
         int gradyear = sc.nextInt();
        
        
        System.out.println("--------Student Details--------");
        System.out.println("Name: " + name);
        System.out.println("Branch Name: " + BranchName);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Graduation Year: " + gradyear);
        sc.close();
    }
}
