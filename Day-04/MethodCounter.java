

public class MethodCounter {
    static int count=0;
    static void increment() {
        count++;
    }
    static void displayCount() {
        System.out.println("count: " + count);
    }
    public static void main(String[] args) {
        increment();
         displayCount();
        increment();
         displayCount();
        increment();
        displayCount();
        increment();
         displayCount();
         increment();
          displayCount();
    }
    
}
