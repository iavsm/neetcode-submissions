class Solution {
    int k = 0;
    public int removeElement(int[] nums, int val) {
        for(int i = 0 ; i <= nums.length - 1 ; i++) {
            if(nums[i] != val) {
               nums[k] = nums[i];
               k++;  
            }
        }
        return k;
    }
}