package D3T1;


import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n < 2) {
            System.out.println("At least two elements required");
            return;
        }

        int min = arr[0];
        int maxDiff = arr[1] - arr[0];

        for (int i = 1; i < n; i++) {

            int diff = arr[i] - min;

            if (diff > maxDiff) {
                maxDiff = diff;
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        if (maxDiff <= 0) {
            System.out.println("No positive difference found");
        } else {
            System.out.println("Maximum Difference: " + maxDiff);
        }
    }
}