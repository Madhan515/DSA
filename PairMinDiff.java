package D4T2;

import java.util.Arrays;

public class PairMinDiff {
    public static void main(String[] args) {
        int[] a = {8, 1, 5, 12, 3};

        Arrays.sort(a);

        int min = Integer.MAX_VALUE;
        int x = 0, y = 0;

        for (int i = 1; i < a.length; i++) {
            int diff = a[i] - a[i - 1];

            if (diff < min) {
                min = diff;
                x = a[i - 1];
                y = a[i];
            }
        }

        System.out.println("Pair: " + x + ", " + y);
        System.out.println("Difference: " + min);
    }
}
