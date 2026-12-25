class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n + 2][2];

        for (int i = n - 1; i >= 0; i--) {

            int buy = dp[i + 1][0] - prices[i];
            int skip = dp[i + 1][1];

            dp[i][1] = Math.max(buy, skip);

            int sell = dp[i + 2][1] + prices[i];
            int hold = dp[i + 1][0];

            dp[i][0] = Math.max(sell, hold);
        }

        return dp[0][1];
    }
}
