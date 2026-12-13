package D13T;


import java.util.Scanner;

public class SmallestWindowContainingAllCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String t = sc.nextLine();

        int[] freq = new int[65536];

        for (char c : t.toCharArray())
            freq[c]++;

        int left = 0, start = 0;
        int count = t.length();
        int min = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

            if (freq[c] > 0)
                count--;

            freq[c]--;

            while (count == 0) {

                if (right - left + 1 < min) {
                    min = right - left + 1;
                    start = left;
                }

                char ch = s.charAt(left++);

                freq[ch]++;

                if (freq[ch] > 0)
                    count++;
            }
        }

        System.out.println(min == Integer.MAX_VALUE ?
            "No Window" : s.substring(start, start + min));
    }
}