import java.util.Scanner;

public class MatrixDemo {
    static void display(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = scanner.nextInt();
        int[][] arr= new int[rows][cols];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }
        System.out.println("The matrix is:");
        display(arr);
        int total=0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                total += arr[i][j];
            }
        }
        System.out.println("Sum: " + total);
        System.out.println("Total elements: " + (rows * cols));
        scanner.close();
    }
}
