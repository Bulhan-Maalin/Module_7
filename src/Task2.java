import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //Task 2: Example 1
        System.out.println("Example 1:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //Task 2: Example 2
        System.out.println("\nExample 2:");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //Task 2: Example 3
        System.out.println("\nExample 3:");
        for (int i  = 5; i >= 1; i--) {
            for (int j = 5; j >= i; j++);
            System.out.println("*****");
        }
        System.out.println();
    }
}
