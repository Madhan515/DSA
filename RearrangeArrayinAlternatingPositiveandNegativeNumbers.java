package D13T;


import java.util.Arrays;
import java.util.Scanner;

public class RearrangeArrayinAlternatingPositiveandNegativeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int[] pos = new int[n];
        int[] neg = new int[n];

        int p = 0, q = 0;

        for (int x : a) {
            if (x >= 0)
                pos[p++] = x;
            else
                neg[q++] = x;
        }

        int i = 0, j = 0, k = 0;

        while (i < p && j < q) {
            a[k++] = pos[i++];
            a[k++] = neg[j++];
        }

        while (i < p)
            a[k++] = pos[i++];

        while (j < q)
            a[k++] = neg[j++];

        System.out.println(Arrays.toString(a));
    }
}
