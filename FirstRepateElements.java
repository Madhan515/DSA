package D4T2;


import java.util.HashSet;

public class FirstRepateElements {
    public static void main(String[] args) {
        int[] a = {10, 5, 3, 4, 3, 5, 6};

        HashSet<Integer> set = new HashSet<>();
        int result = -1;

        for (int i = a.length - 1; i >= 0; i--) {
            if (set.contains(a[i]))
                result = a[i];

            set.add(a[i]);
        }

        System.out.println("First Repeating: " + result);
    }
}