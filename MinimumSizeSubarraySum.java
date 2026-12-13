package D13T;


import java.util.Scanner;

public class MinimumSizeSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int target = sc.nextInt();

        int left = 0, sum = 0;
        int min = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {

            sum += a[right];

            while (sum >= target) {
                min = Math.min(min, right - left + 1);
                sum -= a[left++];
            }
        }

        System.out.println(min == Integer.MAX_VALUE ? 0 : min);
    }
}
