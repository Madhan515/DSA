package D5T;

public class DuplicateMissingNumber {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 4, 5};
        int n = a.length;

        int[] freq = new int[n + 1];

        for (int x : a)
            freq[x]++;

        int duplicate = -1, missing = -1;

        for (int i = 1; i <= n; i++) {
            if (freq[i] == 2) duplicate = i;
            if (freq[i] == 0) missing = i;
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}