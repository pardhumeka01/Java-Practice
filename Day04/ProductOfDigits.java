package Day04;
import java.util.Scanner;
public class ProductOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        num=Math.abs(num);
        int product=1;
        if(num==0){
            product=0;
        }
        else{
            while(num>0){
                product=product*(num%10);
                num=num/10;
            }
        }
        System.out.println("The product of digits is: " + product);
        sc.close();
    }
}
