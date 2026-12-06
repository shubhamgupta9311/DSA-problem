class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int[] arr = new int[nums.length];

        int ep = 0;
        int od = 1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 2 == 0) {
                arr[ep] = nums[i];
                ep += 2;
            } else {
                arr[od] = nums[i];
                od+=2;
            }

        }
return arr;
    }
}