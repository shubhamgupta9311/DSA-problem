class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        //create an arraylist
        ArrayList<int[]> list = new ArrayList<int[]>();
        int p1 = 0;
        int p2 = 0;

        while (p1 < nums1.length && p2 < nums2.length) {
            if (nums1[p1][0] == nums2[p2][0]) {

                nums1[p1][1] += nums2[p2][1];
                list.add(nums1[p1]);
                p1++;
                p2++;
            } else {
                if (nums1[p1][0] < nums2[p2][0]) {
                    list.add(nums1[p1]);
                    p1++;
                } else {
                    list.add(nums2[p2]);
                    p2++;
                }

            }

        }

        //remaining element
        if (p1 < nums1.length) {
            while (p1 < nums1.length) {
                list.add(nums1[p1]);
                p1++;
            }
        }
        if (p2 < nums2.length) {
            while (p2 < nums2.length) {
                list.add(nums2[p2]);
                p2++;
            }
        }

        return list.toArray(new int[list.size()][2]);

    }
}