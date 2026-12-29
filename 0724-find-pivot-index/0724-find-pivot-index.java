class Solution {
    public int pivotIndex(int[] nums) {
        //total sum
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int left = 0;
        int right;
        for (int i = 0; i < nums.length; i++) {
            // if (i == 0) {
            //     left = 0;
            // } else {
            //     left += nums[i - 1];
            // }

            right = sum - left - nums[i];
            if (left == right) {
                return i;
            }

            left+=nums[i];

        }

        return -1;

    }
}