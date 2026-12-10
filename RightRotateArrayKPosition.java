package D4T2;

public class RightRotateArrayKPosition {
    static void reverse(int[] a, int l, int r) {
        while (l < r) {
            int t = a[l];
            a[l++] = a[r];
            a[r--] = t;
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int k = 2, n = a.length;

        if (n > 0) {
            k %= n;
            reverse(a, 0, n - 1);
            reverse(a, 0, k - 1);
            reverse(a, k, n - 1);
        }

        for (int x : a) System.out.print(x + " ");
    }
}