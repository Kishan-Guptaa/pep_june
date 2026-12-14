class Solution {
    public int maxJump(int[] stones) {
       int n = stones.length;
       int[] dp = new int[n];
       Arrays.fill(dp , -1);
       return helper(n-1, dp, stones);
    }
    private int helper(int ind, int[] dp, int[] stones){
         if (ind == 1) {
            return stones[1] - stones[0];
        }
        if(dp[ind] != -1){
            return dp[ind];
        }
        int jump = stones[ind] - stones[ind-2];

        dp[ind] = Math.max(jump, helper(ind-1, dp, stones));
        return dp[ind];
    }
}