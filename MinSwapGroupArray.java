package D5T;

public class MinSwapGroupArray {
    public static void main(String[] args) {
        int[] a = {2, 1, 5, 6, 3};
        int k = 3;

        int good = 0;

        for (int n : a)
            if (n <= k) good++;

        int bad = 0;

        for (int i = 0; i < good; i++)
            if (a[i] > k) bad++;

        int min = bad;

        for (int i = good; i < a.length; i++) {

            if (a[i - good] > k) bad--;
            if (a[i] > k) bad++;

            min = Math.min(min, bad);
        }

        System.out.println(min);
    }
}