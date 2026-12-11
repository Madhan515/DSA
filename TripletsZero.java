package D5T;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TripletsZero {
    public static void main(String[] args) {
        int[] a = {-1, 0, 1, 2, -1, -4};

        Arrays.sort(a);
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < a.length - 2; i++) {

            if (i > 0 && a[i] == a[i - 1]) continue;

            int l = i + 1, r = a.length - 1;

            while (l < r) {
                int sum = a[i] + a[l] + a[r];

                if (sum == 0) {
                    res.add(Arrays.asList(a[i], a[l], a[r]));

                    l++;
                    r--;

                    while (l < r && a[l] == a[l - 1]) l++;
                    while (l < r && a[r] == a[r + 1]) r--;
                }
                else if (sum < 0) l++;
                else r--;
            }
        }

        System.out.println(res);
    }
}