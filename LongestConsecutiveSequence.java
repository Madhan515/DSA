package D13T;
    
import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] a = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();

        for (int x : a)
            set.add(x);

        int max = 0;

        for (int x : set) {
            if (!set.contains(x - 1)) {
                int count = 1;
                int num = x;

                while (set.contains(num + 1)) {
                    num++;
                    count++;
                }

                max = Math.max(max, count);
            }
        }

        System.out.println(max);
    }
}