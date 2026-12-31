package Day06;
import java.util.Scanner;
public class CountEvenOdd {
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
            int evenCount=0,oddCount=0;
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
                if(arr[i]%2==0){
                    evenCount++;
                }
                else{
                    oddCount++;
                }
            }
            System.out.println("\nEvenCount :"+evenCount);
            System.out.println("OddCount :"+oddCount);
        }
        sc.close();
    }    
}
