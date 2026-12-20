class Solution {
    public int climbStairs(int n) {
        int res = 0;
        int prev = 0;
        int curr = 1;
        for(int i = 1; i <= n; i++) {
            res = prev + curr;
            int tmp = curr;
            curr += prev;
            prev = tmp;
        }
        return res;
    }
}
