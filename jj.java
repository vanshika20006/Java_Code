import java.util.Scanner;

public class jj {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Check if a number is even or odd
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = scanner.nextInt();
        if (n % 2 == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }
    }
}
