package D4T2;


import java.util.HashMap;

public class FindNonRepatElements {
    public static void main(String[] args) {
        int[] a = {4, 5, 1, 2, 1, 4, 5};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : a)
            map.put(x, map.getOrDefault(x, 0) + 1);

        for (int x : a) {
            if (map.get(x) == 1) {
                System.out.println("First Non-Repeating: " + x);
                return;
            }
        }

        System.out.println("No Non-Repeating Element");
    }
}