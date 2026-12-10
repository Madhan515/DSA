package D4T2;


import java.util.Arrays;

public class RearrangeArrays {
    public static void main(String[] args) {
        int[] a = {2, 0, 3, 1};
        int n = a.length;

        int[] result = new int[n];

        for (int i = 0; i < n; i++)
            result[a[i]] = i;

        System.out.println(Arrays.toString(result));
    }
}