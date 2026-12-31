class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l = 0;
        int r = 0;

        for (int weight : weights) {
            l = Math.max(weight, l);
            r += weight;
        }

        while (l <= r) {
            int currCap = l + (r - l) / 2;
            int currDays = 0;
            int sum = 0;

            for (int weight : weights) {
                sum += weight;

                if (sum >= currCap) {
                    currDays++;

                    if (sum == currCap) {
                        sum = 0;
                    } else {
                        sum = weight;
                    }
                }
            }

            if (sum > 0)
                currDays++;

            if (currDays <= days) {
                r = currCap - 1;
            } else {
                l = currCap + 1;
            }
        }
        return l;
    }
}