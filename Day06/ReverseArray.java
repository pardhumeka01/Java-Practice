package Day06;
import java.util.Scanner;
public class ReverseArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Array size :");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Invalid array size :");
        }
        else{
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter element "+(i+1)+": ");
            arr[i]=sc.nextInt();
        }
        System.out.println("Original Elements : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nReverse Array");
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
    sc.close();
}
    
}
