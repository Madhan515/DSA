package D4T2;


import java.util.HashSet;
import java.util.LinkedHashSet;

public class FindCommonElements {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {3, 4, 5, 6, 7};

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