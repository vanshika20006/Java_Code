//Convert grade (A/B/C) into remarks.
import java.util.Scanner;
public class remark {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your grade (A/B/C):");
        char grade = scanner.next().charAt(0);
        String remark;
        switch (grade) {
            case 'A':
                remark = "Excellent";
                break;
            case 'B':
                remark = "Good";
                break;
            case 'C':
                remark = "Needs Improvement";
                break;
                case 'a':
                remark = "Excellent";
                break;
            case 'b':
                remark = "Good";
                break;
            case 'c':
                remark = "Needs Improvement";
                break;
            default:
                remark = "Invalid grade";
        }
        System.out.println("Your remark: " + remark);
    }
}
