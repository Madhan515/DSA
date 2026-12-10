package D3T1;

public class Task3BruteForce {
    public static void main(String[] args) {

        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        int highest = arr[arr.length - 1];
        int second = Integer.MIN_VALUE;

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < highest) {
                second = arr[i];
                break;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second highest not found");
        } else {
            System.out.println("Second Highest Salary: " + second);
        }
    }
}