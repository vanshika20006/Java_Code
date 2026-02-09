import java.util.Scanner;

public class largest {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter two numbers:");
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        if(n1>n2){
            System.out.println("The largest number is: " + n1);
        } else {
            System.out.println("The largest number is: " + n2);
        }
    }
}
