package Day04;
import java.util.Scanner;
public class PalindronmeChecks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        int Original=num;
        int reverse=0;
        num=Math.abs(num);
        while(num>0){
            reverse=reverse*10+num%10;
            num=num/10;
        }
        if(Original<0){
            reverse=-reverse;
        }
        System.out.println("Reverse :"+reverse);
        if(Original==reverse){
            System.out.println("The number is a Palindrome");
        }
        else{
            System.out.println("The number is not a palindrome");
        }

        sc.close();
    }
}