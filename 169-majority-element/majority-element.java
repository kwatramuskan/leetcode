class Solution {
    public int majorityElement(int[] nums) {
       //Hashing 
       HashMap<Integer,Integer>map = new HashMap<>();
       int n = nums.length;
       for(int i =0; i<n ;i++){
        int count = map.getOrDefault(nums[i],0);
        count++;
        map.put(nums[i],count);
        if(count>n/2){
            return nums[i];
        }
       }
        return -1;
        
    }
}