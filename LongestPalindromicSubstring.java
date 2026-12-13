package D13T;

public class LongestPalindromicSubstring {
    static String longestPalindrome(String s) {
        int start = 0, max = 0;

        for (int i = 0; i < s.length(); i++) {

            for (int j = 0; j <= 1; j++) {
                int left = i;
                int right = i + j;

                while (left >= 0 && right < s.length()
                        && s.charAt(left) == s.charAt(right)) {

                    if (right - left + 1 > max) {
                        start = left;
                        max = right - left + 1;
                    }

                    left--;
                    right++;
                }
            }
        }

        return s.substring(start, start + max);
    }

    public static void main(String[] args) {
        String s = "babad";

        System.out.println(longestPalindrome(s));
    }
}