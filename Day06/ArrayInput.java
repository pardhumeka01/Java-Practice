package Day06;
import java.util.Scanner;
public class ArrayInput {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Arra-1y size :");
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
        System.out.println("----Array Elements-- ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nFirst Element :"+arr[0]);
        System.out.println("Last Element :"+arr[arr.length-1]);
        System.out.println("Array length :"+arr.length);
    
    }sc.close();
}
    
}
