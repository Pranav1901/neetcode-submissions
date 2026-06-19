class Solution {
    public int climbStairs(int n) {
        if(n<=0)return 0;
        if(n<=2)return n;
        int prev2=1;
        int prev =2;
        for(int i = 3;i<=n;i++){
            int cur = prev + prev2;
            prev2 = prev;
            prev = cur;
        }
        return prev;
        
    }
}
