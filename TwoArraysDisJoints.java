package D5T;

import java.util.HashSet;

public class TwoArraysDisJoints {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6, 8};

        HashSet<Integer> set = new HashSet<>();

        for (int n : a)
            set.add(n);

        boolean disjoint = true;

        for (int n : b) {
            if (set.contains(n)) {
                disjoint = false;
                break;
            }
        }

        System.out.println(disjoint);
    }
}