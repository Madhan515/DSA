package D13T;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestSubarraywithEqual0sand1s {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0, max = 0;

        for (int i = 0; i < n; i++) {

            sum += (a[i] == 0) ? -1 : 1;

            if (map.containsKey(sum)) {
                max = Math.max(max, i - map.get(sum));
            }
            else {
                map.put(sum, i);
            }
        }

        System.out.println(max);
    }
}
