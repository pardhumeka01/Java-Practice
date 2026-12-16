package Day04;
import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int originalNum = num;
        int sum = 0;
        int count=0;
        if(num<0){
            System.out.println(originalNum + " is not an Armstrong number.");
        }
        else{
        while(num>0){
            num=num/10;
            count++;
        }
        num=originalNum;
        while(num>0){
            int digit=num%10;
            sum=sum+(int)Math.pow(digit,count);
            num=num/10;
        }
        if(sum==originalNum){
            System.out.println(originalNum + " is an Armstrong number.");
        }
        else{
            System.out.println(originalNum + " is not an Armstrong number.");
        }
    }
    sc.close();
    }
}
