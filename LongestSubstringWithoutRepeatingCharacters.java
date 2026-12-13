package D13T.Primeb;
    
import java.util.Arrays;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s = "abcabcbb";

        int[] last = new int[128];
        Arrays.fill(last, -1);

        int left = 0, max = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            left = Math.max(left, last[c] + 1);

            last[c] = right;

            max = Math.max(max, right - left + 1);
        }

        System.out.println(max);
    }
}