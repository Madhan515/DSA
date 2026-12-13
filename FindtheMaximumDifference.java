package D13T;


import java.util.Scanner;

public class FindtheMaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int min = a[0];
        int maxDiff = 0;

        for (int i = 1; i < n; i++) {

            maxDiff = Math.max(maxDiff, a[i] - min);

            min = Math.min(min, a[i]);
        }

        System.out.println(maxDiff);
    }
}