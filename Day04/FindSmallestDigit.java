package Day04;
import java.util.Scanner;
public class FindSmallestDigit{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        num=Math.abs(num);
        int smallest=9;
        if(num==0){
            smallest=0;
        }
        else{
            while(num>0){
                int digit=num%10;
                num=num/10;
                if(digit<smallest){
                    smallest=digit;
                }
            }
        }
        System.out.println("The smallest digit is: " + smallest);
        sc.close();
    }
}