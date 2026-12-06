class Solution {
    public int minSideJumps(int[] obstacles) {
        int n = obstacles.length;
        int[] dp = {1, 0, 1};
        for(int i=1; i<n; i++){
            for(int lane = 0; lane < 3; lane++){
                if(obstacles[i] == lane + 1){
                    dp[lane] = Integer.MAX_VALUE;
                }
            }
            for(int lane = 0; lane < 3; lane++){

                if(obstacles[i] != lane + 1){

                    int other = Math.min(
                        dp[(lane + 1) % 3],
                        dp[(lane + 2) % 3]
                    );

                    if(other != Integer.MAX_VALUE){
                        dp[lane] = Math.min(dp[lane], other + 1);
                    }
                }
            }
        }
        return Math.min(dp[0], Math.min(dp[1], dp[2]));
    }
}