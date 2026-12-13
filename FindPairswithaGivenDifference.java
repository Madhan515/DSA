package D13T;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class FindPairswithaGivenDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int k = sc.nextInt();

        Set<Integer> set = new HashSet<>();
        Set<String> printed = new HashSet<>();

        for (int x : a) {
            if (set.contains(x - k)) {
                String pair = (x - k) + "," + x;
                if (printed.add(pair))
                    System.out.print("(" + (x - k) + "," + x + ") ");
            }

            if (set.contains(x + k)) {
                String pair = x + "," + (x + k);
                if (printed.add(pair))
                    System.out.print("(" + x + "," + (x + k) + ") ");
            }

            set.add(x);
        }
    }
}
