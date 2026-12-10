package D4T2;


import java.util.ArrayList;
import java.util.Collections;

public class LeadersinArray {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        int max = Integer.MIN_VALUE;
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > max) {
                list.add(arr[i]);
                max = arr[i];
            }
        }

        Collections.reverse(list);
        System.out.println(list);
    }
}