package D13T;


import java.util.Scanner;

public class FindtheSumofPrimeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Math.abs(sc.nextInt());
        int sum = 0;

        while (n > 0) {
            int d = n % 10;

            if (d == 2 || d == 3 || d == 5 || d == 7)
                sum += d;

            n /= 10;
        }

        System.out.println(sum);
    }
}
