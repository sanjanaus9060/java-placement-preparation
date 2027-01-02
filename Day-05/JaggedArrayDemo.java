import java.util.Scanner;

public class JaggedArrayDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        if (rows <= 0) {
            System.out.println("Invalid row size.");
            sc.close();
            return;
        }

        int[][] arr = new int[rows][];

        // Accept array elements
        for (int i = 0; i < rows; i++) {

            System.out.print("Enter size of row " + (i + 1) + ": ");
            int cols = sc.nextInt();

            if (cols <= 0) {
                System.out.println("Invalid column size.");
                sc.close();
                return;
            }

            arr[i] = new int[cols];

            System.out.println("Enter elements:");

            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int count = 0;
        int sum = 0;

        // Display jagged array
        System.out.println("Jagged array:");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
                sum += arr[i][j];
                count++;
            }

            System.out.println();
        }

        System.out.println("Total elements: " + count);
        System.out.println("Sum: " + sum);

        sc.close();
    }
}