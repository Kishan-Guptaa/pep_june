class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n > m ){
            return false;
        }
        int i = 0;
        int j = 0;

        for(int k = 0; k < m; k++){
            if(j < n && s.charAt(j) == t.charAt(k)){
                j++;
            }
            j = Math.max(j, i + 1);
            if(i < n && s.charAt(i) == t.charAt(k)){
                i++;
            }
        }
        return j >= n;
    }
}