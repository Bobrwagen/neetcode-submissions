class Solution {
    public int countSubstrings(String s) {
        int[][] dp = new int[s.length()][s.length()];
        boolean[][] bdp = new boolean[s.length()][s.length()];
        for(int i = s.length()-1; i>= 0; i--) {
            for(int j = i; j < s.length(); j++) {
                if(s.charAt(i) == s.charAt(j)) {
                    if(j-i<=2) {
                        bdp[i][j] = true;
                    }
                    else {
                        bdp[i][j] = bdp[i+1][j-1] ? true : false;
                    }
                }
                int factor = bdp[i][j] ? 1 : 0;
                if(j-i<2) {
                    if(i == j) {
                        dp[i][j] = factor;
                    }
                    else{
                    dp[i][j] = factor + dp[i][j-1] + dp[i+1][j];
                    }
                }
                else {
                    dp[i][j] = factor + dp[i][j-1] + dp[i+1][j] - dp[i+1][j-1];
                }
            }
        }
        return dp[0][s.length()-1];
    }
}
