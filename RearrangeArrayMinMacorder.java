package D5T;


import java.util.Arrays;

public class RearrangeArrayMinMacorder {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int n = arr.length;

        int[] result = new int[n];

        int left = 0, right = n - 1;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0)
                result[i] = arr[right--];
            else
                result[i] = arr[left++];
        }

        System.out.println(Arrays.toString(result));
    }
}