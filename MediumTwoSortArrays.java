package D5T;

public class MediumTwoSortArrays {
    public static void main(String[] args) {
        int[] a = {1, 3};
        int[] b = {2};

        if (a.length > b.length) {
            int[] temp = a;
            a = b;
            b = temp;
        }

        int n = a.length, m = b.length;
        int low = 0, high = n;

        while (low <= high) {
            int i = (low + high) / 2;
            int j = (n + m + 1) / 2 - i;

            int l1 = i == 0 ? Integer.MIN_VALUE : a[i - 1];
            int r1 = i == n ? Integer.MAX_VALUE : a[i];

            int l2 = j == 0 ? Integer.MIN_VALUE : b[j - 1];
            int r2 = j == m ? Integer.MAX_VALUE : b[j];

            if (l1 <= r2 && l2 <= r1) {
                if ((n + m) % 2 == 0)
                    System.out.println(((double)Math.max(l1, l2) +
                                        Math.min(r1, r2)) / 2);
                else
                    System.out.println(Math.max(l1, l2));

                return;
            }

            if (l1 > r2)
                high = i - 1;
            else
                low = i + 1;
        }
    }
}