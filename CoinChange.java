package D13T;


import java.util.Scanner;

public class CoinChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] coins = new int[n];

        for (int i = 0; i < n; i++)
            coins[i] = sc.nextInt();

        int amount = sc.nextInt();

        long[] dp = new long[amount + 1];

        dp[0] = 1;

        for (int coin : coins) {

            for (int j = coin; j <= amount; j++) {
                dp[j] += dp[j - coin];
            }
        }

        System.out.println(dp[amount]);
    }
}
