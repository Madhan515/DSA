package D5T;


import java.util.HashMap;

public class MaxOccurringElements {
    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int n : arr)
            map.put(n, map.getOrDefault(n, 0) + 1);

        int ans = Integer.MAX_VALUE;
        int maxFreq = 0;

        for (int n : map.keySet()) {

            int freq = map.get(n);

            if (freq > maxFreq ||
               (freq == maxFreq && n < ans)) {

                maxFreq = freq;
                ans = n;
            }
        }

        System.out.println(ans);
    }
}