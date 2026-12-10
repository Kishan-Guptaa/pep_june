class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int opelength = operations.length;
        int n = nums.length;
        for(int i=0; i<opelength; i++){
            int toreplace = operations[i][0];
            int withreplace = operations[i][1];
            for(int j=0; j<n; j++){
                if(nums[j] == toreplace){
                    nums[j] = withreplace;
                    break;
                }
            }
        }
        return nums;
    }
}