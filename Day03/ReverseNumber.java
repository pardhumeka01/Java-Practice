import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        long n = Math.abs((long) num);
        long reverse = 0;

        while (n > 0) {
            long digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        if (num < 0) {
            reverse = -reverse;
        }

        System.out.println("Reversed Number: " + reverse);
        sc.close();
    }
}