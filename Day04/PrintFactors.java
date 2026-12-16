package Day04;
import java.util.Scanner;
public class PrintFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        System.out.print("Factors of " + num + " are: ");
        if(num<=0){
            System.out.println("Please enter a positive integer.");
        }
        else{
            for(int i=1;i<=num;i++){
                if(num%i==0){
                    System.out.print(i + " ");
                }
            }
        }
        sc.close();
    }
}
