class Solution {
    private int helper(int[] coins, int row, int amount, int[][] dp){
        if(row == 0){
            if(amount % coins[0] == 0){
                return amount / coins[0];
            }
            else{
                return Integer.MAX_VALUE;
            }
        }
        if(dp[row][amount] != -1){
            return dp[row][amount];
        }
        int notTaken = helper(coins,row-1, amount, dp);
        int taken = Integer.MAX_VALUE;
        if(amount >= coins[row]){
           int curr =  helper(coins, row, amount - coins[row], dp);
           if(curr != Integer.MAX_VALUE){
            taken = 1 + curr;
           }
        }
        return dp[row][amount] = Math.min(taken, notTaken);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        int result = helper(coins, n-1, amount, dp);
        if(result == Integer.MAX_VALUE){
            return -1;
        }
        else{
            return result;
        }
    }
}