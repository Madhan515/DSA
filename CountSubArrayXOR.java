package D4T2;

import java.util.HashMap;

public class CountSubArrayXOR {
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 6, 4};
        int k = 6, xor = 0, count = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int x : arr) {
            xor ^= x;

            count += map.getOrDefault(xor ^ k, 0);
            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        System.out.println(count);
    }
}
