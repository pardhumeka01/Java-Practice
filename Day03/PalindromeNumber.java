import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int original = num;
        long n = Math.abs((long) num);
        long reverse = 0;

        while (n > 0) {
            long digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        if (original >= 0 && original == reverse) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }

        sc.close();
    }
}