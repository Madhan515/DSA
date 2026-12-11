package D5T;

public class MinSumLengthSubArrayk {
    public static void main(String[] args) {
        int[] a = {2, 3, 1, 2, 4, 3};
        int k = 7;

        int left = 0, min = Integer.MAX_VALUE;
        int sum = 0;

        for (int right = 0; right < a.length; right++) {
            sum += a[right];

            while (sum >= k) {
                min = Math.min(min, right - left + 1);
                sum -= a[left++];
            }
        }

        System.out.println(min == Integer.MAX_VALUE ? 0 : min);
    }
}