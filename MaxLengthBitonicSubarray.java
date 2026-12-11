package D5T;

public class MaxLengthBitonicSubarray {
    public static void main(String[] args) {
        int[] a = {12, 4, 78, 90, 45, 23};
        int n = a.length;

        int[] inc = new int[n];
        int[] dec = new int[n];

        for (int i = 0; i < n; i++) {
            inc[i] = 1;
            if (i > 0 && a[i] > a[i - 1])
                inc[i] = inc[i - 1] + 1;
        }

        for (int i = n - 1; i >= 0; i--) {
            dec[i] = 1;
            if (i < n - 1 && a[i] > a[i + 1])
                dec[i] = dec[i + 1] + 1;
        }

        int max = 1;

        for (int i = 0; i < n; i++)
            max = Math.max(max, inc[i] + dec[i] - 1);

        System.out.println(max);
    }
}