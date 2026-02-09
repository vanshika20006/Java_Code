//Count digits in a number.
import java.util.Scanner;
public class countdigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number to count its digits:");
        int number = scanner.nextInt();
        int count = 0;

        while (number != 0) {
            number /= 10;
            count++;
        }

        System.out.println("The number of digits is: " + count);
    }
}
