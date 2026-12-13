package D13T;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class FindLeadersinanArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int max = Integer.MIN_VALUE;
        List<Integer> list = new ArrayList<>();

        for (int i = n - 1; i >= 0; i--) {
            if (a[i] >= max) {
                list.add(a[i]);
                max = a[i];
            }
        }

        Collections.reverse(list);

        System.out.println(list);
    }
}
