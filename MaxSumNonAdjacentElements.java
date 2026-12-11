package D5T;

public class MaxSumNonAdjacentElements {
    public static void main(String[] args) {
        int[] a = {3, 2, 7, 10};

        int prev1 = 0, prev2 = 0;

        for (int n : a) {
            int curr = Math.max(prev1, prev2 + n);

            prev2 = prev1;
            prev1 = curr;
        }

        System.out.println(prev1);
    }
}