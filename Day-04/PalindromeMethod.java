import java.util.Scanner;
public class PalindromeMethod {
    static long reverse(int n){
    
        long reverse=0;
        while(n>0){
            int digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }
            return reverse;
        
    }
    static boolean isPalindrome(int n){
       return n==reverse(n);
           
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        if (num < 0) {
    System.out.println("Invalid input.");
} else if (isPalindrome(num)) {
    System.out.println(num + " is a palindrome.");
} else {
    System.out.println(num + " is not a palindrome.");
}
    sc.close();
    }
}
