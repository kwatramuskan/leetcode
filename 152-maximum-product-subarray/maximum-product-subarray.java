class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length ;
        //Kadaane Algorithm 
        int product = 1 ;
        int maxi = Integer.MIN_VALUE;
        int min = 1;
        for(int i = 0; i<n ;i++){
            if(nums[i]<0){
                int temp = product ;
                product = min;
                min = temp;
            }
            product = Math.max(nums[i], product*nums[i]);
            min = Math.min(nums[i], min*nums[i]);
            if(product>maxi){
                maxi = product;
            }
        }
        return maxi;
        
    }
}