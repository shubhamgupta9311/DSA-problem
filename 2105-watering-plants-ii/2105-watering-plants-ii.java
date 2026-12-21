class Solution {
    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int n = plants.length;
        int lp = 0;
        int rp = n - 1;
        int capA = capacityA;
        int capB = capacityB;
        int refill = 0;
        while (lp <= rp) {
            if (lp == rp) {
                if (capA > capB) {
                    if (capA < plants[lp]) {
                        refill++;
                    }
                } else if (capA < capB) {
                    if (capB < plants[rp]) {
                        refill++;
                    }
                } else {
                    if (capA < plants[lp]) {
                        refill++;
                    }
                }
                lp++;
                rp--;
            }

            else {
                if (capA < plants[lp]) {
                    refill++;
                    capA = capacityA;
                }
                capA -= plants[lp];
                lp++;
                if (capB < plants[rp]) {
                    refill++;
                    capB = capacityB;
                }
                capB -= plants[rp];
                rp--;
            }

        }


return refill;
    }
}