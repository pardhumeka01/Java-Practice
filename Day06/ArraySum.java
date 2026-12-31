package Day06;

import java.util.Scanner;

public class ArraySum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
        } else {

            int[] arr = new int[n];

            // Read array elements
            for (int i = 0; i < arr.length; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                arr[i] = sc.nextInt();
            }

            // Display original array
            System.out.println("\nOriginal Array:");
            long sum=0;
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
                sum+=arr[i];
            }
        
            System.out.println("\nSum of Elements :"+sum);

            
        }

        sc.close();
    }
}