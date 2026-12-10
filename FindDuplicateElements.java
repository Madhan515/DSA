package D4T2;


import java.util.HashSet;

public class FindDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int x : arr) {
            if (!set.add(x))
                duplicate.add(x);
        }

        System.out.println(duplicate);
    }
}
