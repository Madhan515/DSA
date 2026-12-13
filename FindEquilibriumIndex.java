package D13T;


import java.util.Scanner;

public class FindEquilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            total += a[i];
        }

        int left = 0;
        int ans = -1;

        for (int i = 0; i < n; i++) {
            total -= a[i];

            if (left == total) {
                ans = i;
                break;
            }

            left += a[i];
        }

        System.out.println(ans);
    }
}