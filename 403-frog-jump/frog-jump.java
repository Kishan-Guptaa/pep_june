class Solution {
    public boolean canCross(int[] stones) {
        int n = stones.length;
        if(stones[1] != 1){
            return false;
        }

        HashMap<Integer, HashSet<Integer>>dp = new HashMap<>();
        for(int i=0; i<n; i++){
            dp.put(stones[i], new HashSet<>());
        }

        dp.get(1).add(1);

        for(int i=1; i<n; i++){
            int currentStone = stones[i];
            for(int jump : dp.get(currentStone)){
                for(int nextJump = jump-1; nextJump <= jump+1; nextJump++){
                    
                    if(nextJump <= 0){
                        continue;
                    }
                    int nextPosition = nextJump + currentStone;

                    if(dp.containsKey(nextPosition)){
                        dp.get(nextPosition).add(nextJump);
                    }

                }

            }
        }

         return !dp.get(stones[n - 1]).isEmpty();
    }
}