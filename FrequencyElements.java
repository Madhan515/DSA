package D4T2;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class FrequencyElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4, 2};

        HashMap<Integer, Integer> map = new LinkedHashMap<>();

        for (int x : arr)
            map.put(x, map.getOrDefault(x, 0) + 1);

        for (int x : map.keySet())
            System.out.println(x + " = " + map.get(x));
    }
}