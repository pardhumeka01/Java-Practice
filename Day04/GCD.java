package Day04;
import java.util.Scanner;
public class GCD {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num1 :");
        int num1=sc.nextInt();
        System.out.println("Enter num2 :");
        int num2=sc.nextInt();
        int gcd = 1;
        int smaller = Math.min(num1, num2);
        for(int i=1;i<=smaller;i++){
            if(num1%i==0 && num2%i==0){
                gcd = i;
            }
        }
        System.out.println("GCD of " + num1 + " and " + num2 + " is: " + gcd);
        sc.close();
    }
}