package D5T;

import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeSet;

public class ReplaceElements {
    public static void main(String[] args) {
        int[] arr = {40,30,20,10};

        TreeSet<Integer> set = new TreeSet<>();
        for(int n : arr) set.add(n);

        HashMap<Integer, Integer> map = new HashMap<>();
        int rank = 1;

        for(int n : set) map.put(n, rank++);

        for(int i = 0; i < arr.length; i++) arr[i] = map.get(arr[i]);

        System.out.println(Arrays.toString(arr));
    }
}
