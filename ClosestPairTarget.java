package D5T;

public class ClosestPairTarget {
    public static void main(String[] args) {
        int[] a = {10, 22, 28, 29, 30, 40};
        int k = 54;

        int l = 0, r = a.length - 1;
        int best = Integer.MAX_VALUE;
        int x = 0, y = 0;

        while (l < r) {
            int sum = a[l] + a[r];

            if (Math.abs(sum - k) < best) {
                best = Math.abs(sum - k);
                x = a[l];
                y = a[r];
            }

            if (sum < k) l++;
            else r--;
        }

        System.out.println(x + " + " + y + " = " + (x + y));
    }
}