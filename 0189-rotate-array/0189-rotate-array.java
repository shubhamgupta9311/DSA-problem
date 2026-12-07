class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        //edge cases
        if (k == 0 || k == n) {
            return;
        }

if(k>n){
    k=k%n;
}
        if(n==1){
            return;
        }

        //1. reverese the whole array
        int lp = 0;
        int rp = n - 1;
        while (lp <= rp) {
            int temp = nums[rp];
            nums[rp] = nums[lp];
            nums[lp] = temp;
            lp++;
            rp--;
        }

        //reverse the first k element
        //reseeting pointer
        lp = 0;
        rp = k - 1;

        while (lp <= rp) {
            int temp = nums[rp];
            nums[rp] = nums[lp];
            nums[lp] = temp;
            lp++;
            rp--;
        }

        //reversing the remaining element;
        lp = k;
        rp = n - 1;
        while (lp <= rp) {
            int temp = nums[rp];
            nums[rp] = nums[lp];
            nums[lp] = temp;
            lp++;
            rp--;
        }

        return;

    }
}