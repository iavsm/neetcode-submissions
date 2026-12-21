class Solution {
    public int[] getConcatenation(int[] nums) {

        int length = 2 * nums.length;
        int oldArrayInsertionIndex = 0;

        if(nums.length == 0) {
            return new int[0];
        }

        int[] ans = new int[length];

        for (int i = 0 ; i < length; i++ ) {
            ans[i] = nums[oldArrayInsertionIndex];
            oldArrayInsertionIndex++;

            if(oldArrayInsertionIndex == nums.length) {
                oldArrayInsertionIndex = 0;
            }
        }

        return ans;
        
    }
}