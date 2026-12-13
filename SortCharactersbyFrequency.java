package D13T;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SortCharactersbyFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        List<Character> list = new ArrayList<>(map.keySet());

        list.sort((a, b) -> {
            int diff = map.get(b) - map.get(a);
            return diff != 0 ? diff : a - b;
        });

        StringBuilder ans = new StringBuilder();

        for (char c : list) {
            for (int i = 0; i < map.get(c); i++)
                ans.append(c);
        }

        System.out.println(ans);
    }
}