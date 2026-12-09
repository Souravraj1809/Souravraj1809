class Solution {
    public int firstMatchingIndex(String s) {
        int res = Integer.MAX_VALUE;
        int n = s.length();
        for(int i = 0;i< n ;i++){
            char ch = s.charAt(i);
            char ch1  = s.charAt(n -1 - i);
            if(ch == ch1){
                int ans = i;
                res = Math.min(ans,res);
            }
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }
}