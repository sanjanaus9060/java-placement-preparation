import java.util.Scanner;

public class ArraySumAverage {
   
    static int findSum(int[] arr) {
        int total = 0;
        for (int num : arr) {
            total += num;
        }
        return total;
    }
    static double findAverage(int[] arr) {
        int sum = findSum(arr);
        return (double) sum / arr.length;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = scanner.nextInt();
        if(n <= 0) {
            System.out.println("Array size must be greater than 0.");
            scanner.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println("Sum: " + findSum(arr));
        System.out.println("Average: " + findAverage(arr));
        scanner.close();
    }
}
