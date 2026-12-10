package D4T2;

import java.util.LinkedHashSet;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 3, 5};

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int x : arr)
            set.add(x);

        System.out.println(set);
    }
}