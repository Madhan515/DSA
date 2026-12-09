package D3T1;
    
import java.util.HashSet;

public class Task2Optimized {
    public static void main(String[] args) {

        int[] arr = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        boolean found = false;

        for (int num : arr) {

            int complement = target - num;

            if (set.contains(complement)) {
                System.out.println(complement + " + "
                        + num + " = " + target);
                found = true;
                break;
            }

            set.add(num);
        }

        if (!found) {
            System.out.println("Pair not found");
        }
    }
}