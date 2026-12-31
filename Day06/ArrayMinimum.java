package Day06;
import java.util.Scanner;
public class ArrayMinimum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size :");
        int num=sc.nextInt();
        if(num<=0){
            System.out.println("Invalid number ");
        }
        else{
            int[] arr=new int[num];
            for(int i=0;i<arr.length;i++){
                System.out.println("Element "+(i+1)+" :");
                arr[i]=sc.nextInt();
            }
            System.out.println("Original array :");
            int smallest=arr[0];
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
                if(smallest>arr[i]){
                    smallest=arr[i];
                }
            }
            System.out.print("\nSmallest Number : "+smallest);
        }
        sc.close();
    }    
}
