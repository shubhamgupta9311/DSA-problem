class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int index = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            //reverse whole array
            int lp = 0;
            int rp = n - 1;
            while (lp <= rp) {
                int temp = nums[lp];
                nums[lp] = nums[rp];
                nums[rp] = temp;

                lp++;
                rp--;
            }
        }

        else {

            for (int i = n - 1; i >= 0; i--) {
                if (nums[i] > nums[index]) {
                    //swap
                    int temp = nums[i];
                    nums[i] = nums[index];
                    nums[index] = temp;
                    break;
                }
            }

            //reverse the rest suffix
            int lp = index + 1;
            int rp = n - 1;

            while (lp <= rp) {
                int temp = nums[lp];
                nums[lp] = nums[rp];
                nums[rp] = temp;

                lp++;
                rp--;
            }

        }

    }
}