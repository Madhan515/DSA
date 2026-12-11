package D5T;

public class MinNumberJumps {
    public static void main(String[] args) {
        int[] a = {2, 3, 1, 1, 4};

        int jumps = 0, steps = 0, maxReach = 0;

        if (a.length <= 1) {
            System.out.println(0);
            return;
        }

        for (int i = 0; i < a.length - 1; i++) {

            maxReach = Math.max(maxReach, i + a[i]);
            steps--;

            if (steps == 0) {
                jumps++;

                if (i >= maxReach) {
                    jumps = -1;
                    break;
                }

                steps = maxReach - i;
            }
        }

        System.out.println(jumps);
    }
}