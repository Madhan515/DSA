package D13T;


import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class FindtheUnionofTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int m = sc.nextInt();
        int[] b = new int[m];

        for (int i = 0; i < m; i++)
            b[i] = sc.nextInt();

        Set<Integer> set = new LinkedHashSet<>();

        for (int x : a)
            set.add(x);

        for (int x : b)
            set.add(x);

        System.out.println(set);
    }
}
