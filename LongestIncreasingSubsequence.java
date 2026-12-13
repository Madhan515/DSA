package D13T;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {

        int[] a = {10, 9, 2, 5, 3, 7, 101, 18};

        int[] tail = new int[a.length];
        int size = 0;

        for (int x : a) {

            int l = 0, r = size;

            while (l < r) {
                int mid = l + (r - l) / 2;

                if (tail[mid] < x)
                    l = mid + 1;
                else
                    r = mid;
            }

            tail[l] = x;

            if (l == size)
                size++;
        }

        System.out.println(size);
    }
}