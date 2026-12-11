package D5T;


import java.util.HashMap;

public class MinDistanceSameElements {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 1, 4, 1};

        HashMap<Integer, Integer> map = new HashMap<>();
        int max = 0;

        for (int i = 0; i < a.length; i++) {

            if (map.containsKey(a[i])) {
                max = Math.max(max, i - map.get(a[i]));
            } else {
                map.put(a[i], i);
            }
        }

        System.out.println(max);
    }
}