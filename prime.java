//


import java.util.Scanner;
public class prime {
    boolean Primeno (int n){
        if (n<=1) return false;
        if (n==2) return true;
        for (int i=2;i<=n/2;i++){
            if (n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        prime p = new prime();
        System.out.println("Enter a number: ");
        int x= sc.nextInt();
        if(p.Primeno(x) == true){
            System.out.println(x  + " is prime number");
        }
        else{
            System.out.println(x  + " is not a prime number");
        }
        sc.close();
            
        }
    };
