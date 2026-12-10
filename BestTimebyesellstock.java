package D4T2;

public class BestTimebyesellstock {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

        int min = prices[0], profit = 0;

        for (int i = 1; i < prices.length; i++) {
            profit = Math.max(profit, prices[i] - min);
            min = Math.min(min, prices[i]);
        }

        System.out.println("Maximum Profit: " + profit);
    }
}
