import java.util.Scanner;
public class Eligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter CGPA: ");
        double cgpa = scanner.nextDouble();
        System.out.print("Enter number of backlogs: ");
        int backlog = scanner.nextInt();

       boolean Eligibility = (cgpa >= 7.0 && backlog == 0);
       System.out.println("Eligible for placement: " + Eligibility);   
        scanner.close();
    }
}