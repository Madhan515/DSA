package D13T;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FindtheMostFrequentWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().toLowerCase();

        String[] words = s.split("[^a-z0-9]+");

        Map<String, Integer> map = new HashMap<>();

        for (String w : words) {
            if (!w.isEmpty())
                map.put(w, map.getOrDefault(w, 0) + 1);
        }

        String ans = "";
        int max = 0;

        for (String w : map.keySet()) {
            int count = map.get(w);

            if (count > max ||
                (count == max && w.compareTo(ans) < 0)) {
                max = count;
                ans = w;
            }
        }

        System.out.println(ans);
    }
}