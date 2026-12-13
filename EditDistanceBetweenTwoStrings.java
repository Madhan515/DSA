package D13T;


import java.util.Scanner;

public class EditDistanceBetweenTwoStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        int m = s1.length();
        int n = s2.length();

        int[] dp = new int[n + 1];

        for (int j = 0; j <= n; j++)
            dp[j] = j;

        for (int i = 1; i <= m; i++) {

            int prev = dp[0];
            dp[0] = i;

            for (int j = 1; j <= n; j++) {

                int temp = dp[j];

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev;
                }
                else {
                    dp[j] = 1 + Math.min(
                        prev,
                        Math.min(dp[j], dp[j - 1])
                    );
                }

                prev = temp;
            }
        }

        System.out.println(dp[n]);
    }
}
