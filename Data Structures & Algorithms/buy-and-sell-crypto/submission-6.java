class Solution {
    public int maxProfit(int[] prices) {
        int[] res = new int[2];
        res[0] = prices[0];
        for(int i = 0; i < prices.length; i++) {
            res[1] = Math.max(res[1], prices[i]-res[0]);
            res[0] = Math.min(res[0], prices[i]);
        }
        return res[1];
    }
}
