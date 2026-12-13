package D13T.Primeb;

public class SubarraywithGivenSum {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 7, 5};
        int target = 12;

        int left = 0, sum = 0;

        for (int right = 0; right < a.length; right++) {
            sum += a[right];

            while (sum > target && left <= right)
                sum -= a[left++];

            if (sum == target) {
                for (int i = left; i <= right; i++)
                    System.out.print(a[i] + " ");
                return;
            }
        }

        System.out.println("No subarray found");
    }
}