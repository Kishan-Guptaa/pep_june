class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0;
        long rightSum = 0;

        for(int i=0; i<n; i++){
            rightSum += nums[i];
        }

        long ans = 0;
        long minDiff = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / ( i + 1 );
            long rightAvg = (i == n-1) ? 0 : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff){
                minDiff = diff;
                ans = i;
            }
        }
        return (int)ans;
    }
}