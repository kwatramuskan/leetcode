class Solution {
    public int longestConsecutive(int[] nums) {
      int n = nums.length;
        if(n==0){
            return 0;
        }
        HashSet<Integer> set = new HashSet<>();
        for(int i =0 ; i< n ;i++){
            set.add(nums[i]);
        }
        int longest = 1;
        for(int x : set ){
          
            if(x == Integer.MIN_VALUE|| !set.contains(x-1)){
                int count = 1;
                long current  = x;
                while(current < Integer.MAX_VALUE && set.contains((int)(current+1))){
                    current++;
                    count++;
                }
                longest = Math.max(count , longest);

            }
        }
        return longest;
    }
}