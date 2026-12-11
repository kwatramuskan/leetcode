class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
    Arrays.sort(nums1);
     Arrays.sort(nums2);
    int n = nums1.length;
    int m = nums2.length;
    int i =0;
    int j =0;
    ArrayList<Integer> intersection = new ArrayList <>();
    while(i<n&&j<m){
        if(nums1[i]<nums2[j]){
            i++;
        }else if(nums1[i]>nums2[j]){
            j++;
        }else{
          if(intersection.isEmpty() || 
       intersection.get(intersection.size()-1) != nums1[i]) {
        intersection.add(nums1[i]);
    }
    i++;
    j++;
        }
    }
    int ans[] = new int [intersection.size()];
    for(int k =0; k<intersection.size();k++){
        ans[k] = intersection.get(k);
    }
    return ans;

    }
}
