class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        for(int i = 1; i <= amount; i++) {
            dp[i] = -1;
            for(int c: coins) {
                if(c > i || dp[i-c] == -1) continue;
                dp[i] = dp[i] == -1 || dp[i]-1 > dp[i-c] ? 1 + dp[i-c] : dp[i];
            }
        }
        return dp[amount];
    }
}
