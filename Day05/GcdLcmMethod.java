package Day05;

import java.util.Scanner;

public class GcdLcmMethod {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        if (num1 <= 0 || num2 <= 0) {
            System.out.println("Invalid inputs");
        } else {
            System.out.println("GCD : " + findGCD(num1, num2));
            System.out.println("LCM : " + findLCM(num1, num2));
        }

        sc.close();
    }

    static int findGCD(int a, int b) {

        int gcd = 1;
        int smaller = Math.min(a, b);

        for (long i = 1; i <= smaller; i++) {
            if (a % i == 0 && b % i == 0) {
                gcd = (int) i;
            }
        }

        return gcd;
    }

    static long findLCM(int a, int b) {
        return (long) a * b / findGCD(a, b);
    }
}