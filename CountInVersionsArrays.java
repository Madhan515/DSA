package D5T;

public class CountInVersionsArrays {
    static long count = 0;

    public static void main(String[] args) {
        int[] a = {2, 4, 1, 3, 5};

        sort(a, 0, a.length - 1);

        System.out.println(count);
    }

    static void sort(int[] a, int l, int r) {
        if (l >= r) return;

        int mid = l + (r - l) / 2;

        sort(a, l, mid);
        sort(a, mid + 1, r);

        merge(a, l, mid, r);
    }

    static void merge(int[] a, int l, int mid, int r) {
        int[] temp = new int[r - l + 1];

        int i = l, j = mid + 1, k = 0;

        while (i <= mid && j <= r) {
            if (a[i] <= a[j])
                temp[k++] = a[i++];
            else {
                temp[k++] = a[j++];
                count += mid - i + 1;
            }
        }

        while (i <= mid) temp[k++] = a[i++];
        while (j <= r) temp[k++] = a[j++];

        for (int x = 0; x < temp.length; x++)
            a[l + x] = temp[x];
    }
}