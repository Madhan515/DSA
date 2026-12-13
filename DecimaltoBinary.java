package D13T;

import java.util.Scanner;

public class DecimaltoBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println(0);
            return;
        }

        StringBuilder s = new StringBuilder();

        while (n > 0) {
            s.append(n % 2);
            n /= 2;
        }

        System.out.println(s.reverse());
    }
}