package Day06;
import java.util.Scanner;
public class PositiveNegativeCount {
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
            int positiveCount=0,negativeCount=0,zeroCount=0;
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
                if(arr[i]>0){
                    positiveCount++;
                }
                else if(arr[i]<0){
                    negativeCount++;
                }
                else{
                    zeroCount++;
                }
            }
            System.out.println("\nPositive Count :"+positiveCount);
            System.out.println("Negative Count :"+negativeCount);
            System.out.println("Zero Count :"+zeroCount);
        }
        sc.close();
    }    
}
