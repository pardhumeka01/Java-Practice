package Day05;
import java.util.Scanner;
public class CalculatorMethod {
    static double add(double a,double b){
        return a+b;
    }
    static double subtract(double a,double b){
        return a-b;
    }
    static double multiply(double a,double b){
        return a*b;
    }
    static double divide(double a,double b){
        return a/b;
    }
    static double modulus(double a,double b){
        return a%b;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Ente First number :");
        double num1=sc.nextDouble();
        System.out.println("Enter Operator :");
        char operator=sc.next().charAt(0);
        System.out.println("Enter second number :");
        double num2=sc.nextDouble();
        double result;
        switch(operator){
            case '+':
                result=add(num1,num2);
                System.out.println("Result :"+result);
                break;
            case '-':
                result =subtract(num1, num2);
                System.out.println("Result :"+result);
                break;
            case '*':
                result=multiply(num1, num2);
                System.out.println("Result :"+result);
                break;
            case '/':
                if(num2==0){
                    System.out.println("Not divisible by Zero");
                }
                else{
                result=divide(num1, num2);
                System.out.println("Result :"+result);
                }
                break;
            case '%':
                if(num2==0){
                    System.out.println("Not divisible by Zero");
                }
                else{
                result=modulus(num1, num2);
                System.out.println("Result :"+result);
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
        sc.close();
    }
}
