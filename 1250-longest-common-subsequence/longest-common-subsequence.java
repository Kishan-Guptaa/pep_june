class Solution {
    private int helper(int row, int col, String text1, String text2, int[][] dp){
        if(row < 0 || col < 0){
            return 0;
        }
        if(dp[row][col] != -1){
            return dp[row][col];
        }
        if(text1.charAt(row) == text2.charAt(col)){
            dp[row][col] = 1 + helper(row-1,col-1, text1, text2, dp);
        }
        else{
            dp[row][col] = Math.max(helper(row-1, col, text1, text2,dp), helper(row, col-1, text1, text2, dp));
        }
        return dp[row][col];
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int[][] dp = new int[n+1][m+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return helper(n-1, m-1, text1, text2, dp);
    }
}