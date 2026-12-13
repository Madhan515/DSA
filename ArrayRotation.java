package D13T;
    
import java.util.Arrays;

public class ArrayRotation {
    static void reverse(int[] a, int l, int r) {
        while (l < r) {
            int temp = a[l];
            a[l++] = a[r];
            a[r--] = temp;
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int k = 2, n = a.length;

        k %= n;

        reverse(a, 0, n - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);

        System.out.println(Arrays.toString(a));
    }
}