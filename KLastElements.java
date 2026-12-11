package D5T;

public class KLastElements {
    public static void main(String[] args) {
        int[] a = {7, 10, 4, 3, 20, 15};
        int k = 3;

        System.out.println(findKth(a, k));
    }

    static int findKth(int[] a, int k) {
        int target = a.length - k;
        int low = 0, high = a.length - 1;

        while (low <= high) {
            int pivot = a[high];
            int p = low;

            for (int i = low; i < high; i++) {
                if (a[i] <= pivot) {
                    int t = a[i];
                    a[i] = a[p];
                    a[p] = t;
                    p++;
                }
            }

            int t = a[p];
            a[p] = a[high];
            a[high] = t;

            if (p == target) return a[p];
            else if (p < target) low = p + 1;
            else high = p - 1;
        }

        return -1;
    }
}