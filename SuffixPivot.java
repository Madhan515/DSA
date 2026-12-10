package D4T1;

public class SuffixPivot {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 1, 5, 2, 2};

        int totalSum = 0;
        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }

        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                System.out.println("Index: " + i);
                return;
            }

            leftSum += arr[i];
        }

        System.out.println("Pivot not found");
    }
}