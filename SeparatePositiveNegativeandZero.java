package D13T;


import java.util.Scanner;

public class SeparatePositiveNegativeandZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        int pos = 0, neg = 0, zero = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            if (a[i] > 0)
                pos++;
            else if (a[i] < 0)
                neg++;
            else
                zero++;
        }

        System.out.println("Positive = " + pos);
        System.out.println("Negative = " + neg);
        System.out.println("Zero = " + zero);
    }
}
