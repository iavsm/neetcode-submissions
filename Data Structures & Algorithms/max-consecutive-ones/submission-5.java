class Solution {
    int count = 0;
    int maxCount = 0;
    boolean lastElementIsOne = false;
    public int findMaxConsecutiveOnes(int[] nums) {
        if(nums.length == 0) {
            return 0;
        }

        if(nums.length == 1 && nums[0] == 1) {
            return 1;
        }

        for(int i = 0 ; i <= nums.length - 1; i++) {
            if(nums[i] == 1 ) {
                lastElementIsOne = true;
                if(lastElementIsOne) {
                    count++;
                    if(count > maxCount) {
                    maxCount = count;
                }
                    lastElementIsOne = false;
                }

            } else {
                if(count > maxCount) {
                    maxCount = count;
                }
                count = 0;
            }
        }
        System.out.println(maxCount);
        return maxCount;
    }
}