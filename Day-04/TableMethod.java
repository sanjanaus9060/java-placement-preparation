import java.util.Scanner;       

public class TableMethod { 
    static void printTable(int n){
        for(int i=1;i<=10;i++){
            int result=n*i;
            System.out.println(n+"x"+i+"="+result);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print its multiplication table: ");
        int num = sc.nextInt();
        printTable(num);
        sc.close();
    }

    
}
