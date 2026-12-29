class Solution {

    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        int answer[] = new int[n];

        int leftSum = 0;
        int rightSum;

        for (int i = 0; i < n; i++) {
            rightSum = sum - nums[i] - leftSum;
            answer[i] = Math.abs(rightSum - leftSum);
            leftSum += nums[i];
        }

        return answer;

    }

}