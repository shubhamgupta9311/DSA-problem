class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int cap = capacity;
        int n = plants.length;
        int pt = 0;
        int step = 0;
        while (pt < n) {
            if (capacity >= plants[pt]) {
                capacity -= plants[pt];
                step++;
                pt++;
            } else {
                step += 2 * pt;
                capacity = cap;
            }
        }
        return step;
    }
}