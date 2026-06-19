class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int [n];
        for(int i =0;i<n;i++){
            if(i==0)res[i]=1;
            else res[i]=res[i-1]*nums[i-1];
        }
        int postfix = 1;
        for(int i = n-1;i>=0;i--){
            res[i]*=postfix;
            postfix*=nums[i];
        }
        return res;
    }
} 
/*
0 1  2  3  4
1 1  2  8  48
48 48 24 6  1


*/
