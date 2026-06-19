class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        int[] nums1 = new int [n-1];
        int[] nums2 = new int [n-1];
        for(int i = 0;i<n-1;i++){
            nums1[i]=nums[i]; 
        }
        for(int i = 1;i<n;i++){
            nums2[i-1]=nums[i];
        }
        return Math.max(robAll(nums1),robAll(nums2));
    }
    public int robAll(int[] nums) {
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
