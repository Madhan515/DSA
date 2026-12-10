package D3T1;
    
import java.util.HashSet;

public class Task9Optimized {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;
        int bestStart = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                if (length > maxLength) {
                    maxLength = length;
                    bestStart = num;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print(bestStart + i);

            if (i < maxLength - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }
}