package D4T2;

import java.util.LinkedHashSet;

public class UnionTwoArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {3, 4, 5, 6};

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int x : a) set.add(x);
        for (int x : b) set.add(x);

        System.out.println(set);
    }
}
