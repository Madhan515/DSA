package D4T2;


import java.util.HashSet;

public class LongConsecutiveSequence {
    public static void main(String[] args) {
        int[] a = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();
        for (int x : a) set.add(x);

        int max = 0;

        for (int x : set) {
            if (!set.contains(x - 1)) {
                int count = 1;
                while (set.contains(x + count))
                    count++;

                max = Math.max(max, count);
            }
        }

        System.out.println("Longest Length: " + max);
    }
}