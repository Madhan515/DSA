package D13T;


import java.util.Scanner;

public class CountInversionsinanArray {

    static long mergeSort(int[] a, int l, int r) {
        if (l >= r) return 0;

        int mid = l + (r - l) / 2;

        long count = mergeSort(a, l, mid);
        count += mergeSort(a, mid + 1, r);

        count += merge(a, l, mid, r);

        return count;
    }

    static long merge(int[] a, int l, int mid, int r) {
        int[] temp = new int[r - l + 1];

        int i = l, j = mid + 1, k = 0;
        long count = 0;

        while (i <= mid && j <= r) {

            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
                count += mid - i + 1;
            }
        }

        while (i <= mid)
            temp[k++] = a[i++];

        while (j <= r)
            temp[k++] = a[j++];

        for (i = 0; i < temp.length; i++)
            a[l + i] = temp[i];

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println(mergeSort(a, 0, n - 1));
    }
}