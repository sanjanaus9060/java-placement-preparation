import java.util.Scanner;
public class StudentMarks {
    static int findTotal(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum;
    }
    static double findAverage(int[] marks) {
        int sum = findTotal(marks);
        return (double) sum / marks.length;
    }
    static int findMax(int[] marks) {
        int max = marks[0];
        for (int mark : marks) {
            if (mark > max) {
                max = mark;
            }
        }
        return max;
    }
    static int findMin(int[] marks) {
        int min = marks[0];
        for (int mark : marks) {
            if (mark < min) {
                min = mark;
            }
        }
        return min;
    }
    static int countPassed(int[] marks) {
        int count = 0;
        for (int mark : marks) {
            if (mark >= 40) {
                count++;
            }
        }
        return count;
    }
    static int countFailed(int[] marks) {
        int count = 0;
        for (int mark : marks) {
            if (mark < 40) {
                count++;
            }
        }
        return count;
    }
    static String findGrade(double average) {
        if (average >= 90) {
            return "o";
        } else if (average >= 80) {
            return "A+";
        } else if (average >= 70) {
            return "A";
        } else if (average >= 60) {
            return "B+";
        } else if (average >= 50) {
            return "B";
        } else if(average >= 40) {
            return "C";
        }else{
            return "F";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the name of students: ");
        String name = scanner.nextLine();
        System.out.print("Enter the number of subjects: ");
        int n = scanner.nextInt();
        if(n <= 0){
            System.out.println("Invalid number of subjects.");
            scanner.close();
            return;
        }
        int[] marks = new int[n];
        System.out.println("Enter the marks :");
        for (int i = 0; i < n; i++) {
            marks[i] = scanner.nextInt();
        
        if(marks[i] < 0 || marks[i] > 100){
            System.out.println("Invalid marks entered. Marks should be between 0 and 100.");
            scanner.close();
            return;
        }
    }
        int sum = findTotal(marks);
        double average = findAverage(marks);
        int max = findMax(marks);
        int min = findMin(marks);
        int passed = countPassed(marks);
        System.out.println("-----Student Report-----");
        System.out.println("Student Name: " + name);
        System.out.println("Total marks: " + sum);
        System.out.println("Average marks: " + average);
        System.out.println("Maximum marks: " + max);
        System.out.println("Minimum marks: " + min);
        System.out.println("Number of subjects passed: " + passed);
        int failed = countFailed(marks);
        System.out.println("Number of subjects failed: " + failed);
    String grade = findGrade(average);
       System.out.println("Grade: " + grade);
        if(failed==0){
            System.out.print("overall result:PASS");
        }
        else{
            System.out.print("overall result:Fail");
        }
    
        scanner.close();
    }
}
