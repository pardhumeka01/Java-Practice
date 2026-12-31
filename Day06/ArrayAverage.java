package Day06;
import java.util.Scanner;
public class ArrayAverage {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size  :");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Invalid size");
        }
        else{
            int[] arr=new int[n];
            long sum=0;
            double average=0;
            for(int i=0;i<arr.length;i++){
                System.out.println("Enter element "+(i+1)+": ");
                arr[i]=sc.nextInt();
                sum+=arr[i];
            }
            average=(double)sum/arr.length;
            System.out.println("Sum of Elements :"+sum);
            System.out.println("Average of Elements :"+average);
        }
        sc.close();
    }
}
