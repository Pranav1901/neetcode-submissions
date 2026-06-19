class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int [n+1];
        int[] suffix = new int [n+1];
        for(int i =0;i<=n;i++){
            if(i==0)prefix[i]=1;
            else prefix[i]=prefix[i-1]*nums[i-1];
        }
        for(int i = n;i>=0;i--){
            if(i==n)suffix[i]=1;
            else suffix[i]=suffix[i+1]*nums[i];
        }
        int[] res = new int[n];
        for(int i =0;i<n;i++){
            res[i]= prefix[i]*suffix[i+1];
        }
        return res;
    }
} 
/*
0 1  2  3  4
1 1  2  8  48
48 48 24 6  1


*/
