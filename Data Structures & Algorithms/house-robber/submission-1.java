class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        
        int prev2 = nums[0];
        if(n==1)return prev2;
        int prev =Math.max(nums[0],nums[1]);
        if(n==2)return prev;
        
        for(int i=2;i<n;i++){
            int cur = Math.max(nums[i]+prev2,prev);
            prev2 = prev;
            prev = cur;
        }
        return prev;
    }
}
