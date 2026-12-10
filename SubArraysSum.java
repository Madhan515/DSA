package D4T2;

public class SubArraysSum {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 7, 5};
        int k = 12;

        int sum = 0, left = 0;

        for (int right = 0; right < a.length; right++) {
            sum += a[right];

            while (sum > k && left <= right)
                sum -= a[left++];

            if (sum == k) {
                System.out.println("Start: " + left);
                System.out.println("End: " + right);
                return;
            }
        }

        System.out.println("No subarray found");
    }
}