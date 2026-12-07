class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] arr = new int[nums.length];
        int pt = 0;
        //for element less than pivot
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < pivot) {
                arr[pt] = nums[i];
                pt++;
            }
        }

        //for same element
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == pivot) {
                arr[pt] = nums[i];
                pt++;
            }
        }

        //for element greater than pivot
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > pivot) {
                arr[pt] = nums[i];
                pt++;
            }
        }

        return arr;
    }
}