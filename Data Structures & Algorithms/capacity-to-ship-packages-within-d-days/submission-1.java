class Solution {

    private int daysNeeded(int[] weights, int capacity) {
        int days = 1;
        int load = 0;

        for(int w : weights) {
            if(load + w > capacity) {
                days++;
                load = w;
            }
            else
                load += w;
        }

        return days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;

        for(int w : weights) {
            low = Math.max(low, w);
            high += w;
        }

        int ans = high;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(daysNeeded(weights, mid) <= days) {
                ans = mid;
                high = mid - 1;
            }
            else
                low = mid + 1;
        }

        return ans;
    }
}