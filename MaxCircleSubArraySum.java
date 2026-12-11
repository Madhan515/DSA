package D5T;

public class MaxCircleSubArraySum {
    public static void main(String[] args) {
        int[] arr = {5, -3, 5};

        int total = 0;
        int max = arr[0], min = arr[0];
        int currMax = 0, currMin = 0;

        for (int n : arr) {
            total += n;

            currMax = Math.max(n, currMax + n);
            max = Math.max(max, currMax);

            currMin = Math.min(n, currMin + n);
            min = Math.min(min, currMin);
        }

        int ans = (max < 0) ? max :
                  Math.max(max, total - min);

        System.out.println(ans);
    }
}