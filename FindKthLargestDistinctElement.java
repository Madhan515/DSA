package D13T;


import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;

public class FindKthLargestDistinctElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int k = sc.nextInt();

        Set<Integer> set = new HashSet<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int x : a) {
            if (set.add(x)) {
                pq.add(x);

                if (pq.size() > k)
                    pq.poll();
            }
        }

        System.out.println(pq.size() < k ? -1 : pq.peek());
    }
}