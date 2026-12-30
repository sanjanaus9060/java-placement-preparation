import java.util.Scanner;
public class SumOfDigitsMethod {
    static int sumOfDigits(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum=sum+digit;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        if(num < 0) {
            System.out.println("Invalid input.");
        } else {
            System.out.println("sum of digits of " + num + " is: " + sumOfDigits(num));
        }
        sc.close();
    }
}
