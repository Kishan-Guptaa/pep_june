class Solution {
    private int helper(int m, int n, int[][] dp){
        if(n==0 && m == 0){
            return 1;
        }
        if(m < 0 || n < 0){
            return 0;
        }
        if(dp[m][n] != -1){
            return dp[m][n];
        }
        int pick = helper(m-1,n, dp);
        int notpick = helper(m, n-1, dp);
        return dp[m][n] = pick + notpick;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return helper(m-1, n-1, dp);
    }
}