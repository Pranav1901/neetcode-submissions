class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i : nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        int[][] arr = new int[hm.size()][2];
        int index = 0;
        for(int i :hm.keySet()){
            arr[index][0]=i;
            arr[index][1]=hm.get(i);
            index++;
        }
        Arrays.sort(arr,Comparator.comparingInt(a->a[1]));
        int[] result = new int[k];
        index =0;
        for(int i = arr.length-1;i>=arr.length-k;i--){
            result[index] = arr[i][0];
            index++;
        }
        return result;
    }
}
/*
Use a hash to store the count 
Convert that hashmap into a list or a n,2 array n,0 will store integer and n,1 will store count 
Then return the last k elements

Space Complexity will be O(N)
Time Complexity will be O(NLog(N))




*/
