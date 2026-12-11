package D5T;

public class SubArraysProductLess {
    public static void main(String[] args) {
        int[] a = {10, 5, 2, 6};
        int k = 100;

        int left = 0, count = 0;
        long product = 1;

        for (int right = 0; right < a.length; right++) {
            product *= a[right];

            while (product >= k && left <= right)
                product /= a[left++];

            count += right - left + 1;
        }

        System.out.println(count);
    }
}