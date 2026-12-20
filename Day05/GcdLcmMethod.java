package Day05;
import java.util.Scanner;
public class GcdLcmMethod {
    static int findgcd(int a,int b){
        int gcd=1;
        int smaller=Math.min(a,b);
        for(int i=1;i<=smaller;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        return gcd;
    }
    static int findlcm(int a, int b){
        return a*b/findgcd(a,b);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First number :");
        int num1=sc.nextInt();
        System.out.println("Enter second number :");
        int num2=sc.nextInt();
        if(num1<=0 || num2<=0){
            System.out.println("Invalid inputs");
        }
        else{
        System.out.println("GCD :"+findgcd(num1, num2));
        System.out.println("LCM :"+findlcm(num1,num2));
        }sc.close();
        
    }
}
