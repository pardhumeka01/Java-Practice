package Day06;
import java.util.Scanner;
public class SumEvenOdd{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size :");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Invalid Number :");
        }
        else{
            int[] arr=new int[n];
            for(int i=0;i<arr.length;i++){
                System.out.println("Element "+(i+1)+" :");
                arr[i]=sc.nextInt();
            }
            System.out.println("Original Array :");
            long eSum=0,oSum=0,tSum=0;
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
                if(arr[i]%2==0){
                    eSum+=arr[i];
                }
                else{
                    oSum+=arr[i];
                }
            }
            tSum=eSum+oSum;
            System.out.println("\nEven sum :"+eSum);
            System.out.println("Odd sum :"+oSum);
            System.out.println("Total Sum :"+tSum);

        }
        sc.close();
    }
}