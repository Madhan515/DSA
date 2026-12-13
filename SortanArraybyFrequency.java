package D13T;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SortanArraybyFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++)
            arr[i] = a[i];

        Arrays.sort(arr, (x, y) -> {
            int diff = map.get(x) - map.get(y);
            return diff != 0 ? diff : x - y;
        });

        System.out.println(Arrays.toString(arr));
    }
}