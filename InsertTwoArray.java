package D4T2;


import java.util.HashSet;
import java.util.LinkedHashSet;

public class InsertTwoArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4};
        int[] b = {2, 2, 3, 5};

        HashSet<Integer> set = new HashSet<>();
        LinkedHashSet<Integer> result = new LinkedHashSet<>();

        for (int x : a) set.add(x);

        for (int x : b) {
            if (set.contains(x))
                result.add(x);
        }

        System.out.println(result);
    }
}