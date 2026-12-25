class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int[] notHolding = new int[n + 2];
        int[] holding = new int[n + 2];

        for (int i = n - 1; i >= 0; i--) {

            int buy = holding[i + 1] - prices[i];
            int skip = notHolding[i + 1];

            notHolding[i] = Math.max(buy, skip);

            int sell = notHolding[i + 2] + prices[i];
            int hold = holding[i + 1];

            holding[i] = Math.max(sell, hold);
        }

        return notHolding[0];
    }
}
