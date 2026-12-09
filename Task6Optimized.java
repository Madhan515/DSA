package D3T1;

public class Task6Optimized {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 5, 6, 7};
        int n = 7;

        long expectedSum = (long) n * (n + 1) / 2;

        long actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        long missingID = expectedSum - actualSum;

        System.out.println("Missing ID: " + missingID);
    }
}