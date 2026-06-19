class Solution {
    public int[] singleNumber(int[] nums) {
        int[] res = new int[2];
        int ind = 0;
        Arrays.sort(nums);
        for(int i =0;i<nums.length;i++){
            if(i == 0){
                if(nums[i]!=nums[i+1]){
                    res[ind] = nums[i];
                    ind++;
                }
            }
            else if(i == nums.length-1){
                if(nums[i]!=nums[i-1]){
                    res[ind] = nums[i];
                    ind++;
                }
            }
            else{
                if(nums[i]!=nums[i-1] && nums[i]!=nums[i+1]){
                    res[ind]=nums[i];
                    ind++;
                }
            }
            
        }
        return res;
    }
}