import java.util.Scanner;

public class ArrayMaxMin {
    static int findMax(int[] arr) {
        long max = Long.MIN_VALUE;
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return (int) max;
    }
    static int findMin(int[] arr) {
        long min = Long.MAX_VALUE;
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return (int) min;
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
        System.out.println("Maximum: " + findMax(arr));
        System.out.println("Minimum: " + findMin(arr));
        
        scanner.close();
    }
}
