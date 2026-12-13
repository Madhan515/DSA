package D13T;

import java.util.Scanner;

public class StrongNumber {
    static int fact(int n) {
        int f = 1;

        for (int i = 2; i <= n; i++)
            f *= i;

        return f;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n, sum = 0;

        do {
            sum += fact(temp % 10);
            temp /= 10;
        } while (temp > 0);

        System.out.println(sum == n ?
            "Strong Number" : "Not Strong Number");
    }
}