package D3T1;
 
import java.util.HashSet;

public class Task1Optimized {
    public static void main(String[] args) {

        int[] arr = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        System.out.print("Duplicate IDs: ");

        for (int num : arr) {

            if (!seen.add(num)) {
                if (duplicates.add(num)) {
                    System.out.print(num + " ");
                }
            }
        }
    }
}
