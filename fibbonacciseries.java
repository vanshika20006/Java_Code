import java.util.Scanner;
//Print Fibonacci series up to N terms.
public class fibbonacciseries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of terms for the Fibonacci series:");
        int terms = scanner.nextInt();
        int a = 0, b = 1;
        System.out.println("Fibonacci Series:");
        for (int i = 1; i <= terms; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
