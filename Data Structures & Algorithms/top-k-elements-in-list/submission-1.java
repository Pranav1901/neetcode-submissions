class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i : nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        List<List<Integer>> list = new ArrayList<>();
        for(int i =0;i<nums.length;i++)list.add(new ArrayList<>());

        for(int i : hm.keySet()){
            int value = hm.get(i);
            list.get(value-1).add(i);
        }
        int[] result = new int [k];
        int j = nums.length-1;
        int index = 0;
        while( j>=0){
            for(int i : list.get(j)){
                result[index++] = i;
                if(index >= k)break;
            }
            if(index >= k)break;
            j--;
        }
        return result;


        
    }
}
/*
Brute Force
Use a hash to store the count 
Convert that hashmap into a list or a n,2 array n,0 will store integer and n,1 will store count 
Then return the last k elements

Space Complexity will be O(N)
Time Complexity will be O(NLog(N))

Optimised Approach - Using Bucket sort
So create a array of N size store the 




*/
