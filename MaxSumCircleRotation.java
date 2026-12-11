package D5T;

public class MaxSumCircleRotation {
    public static void main(String[] args) {
        int[] a = {8, 3, 1, 2};
        int n = a.length;

        int sum = 0, curr = 0;

        for (int i = 0; i < n; i++) {
            sum += a[i];
            curr += i * a[i];
        }

        int max = curr;

        for (int i = n - 1; i > 0; i--) {
            curr = curr + sum - n * a[i];
            max = Math.max(max, curr);
        }

        System.out.println(max);
    }
}