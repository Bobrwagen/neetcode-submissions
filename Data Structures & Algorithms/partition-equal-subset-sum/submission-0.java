class Solution {
    private Boolean[][] memo;

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) sum += x;
        if (sum % 2 != 0) return false;

        int target = sum / 2;
        memo = new Boolean[nums.length][target + 1];
        return dfs(0, target, nums);
    }

    private boolean dfs(int i, int remaining, int[] nums) {
        if (remaining == 0) return true;
        if (i == nums.length || remaining < 0) return false;
        if (memo[i][remaining] != null) return memo[i][remaining];

        boolean res = dfs(i + 1, remaining - nums[i], nums)   // take
                   || dfs(i + 1, remaining, nums);            // skip
        memo[i][remaining] = res;
        return res;
    }
}