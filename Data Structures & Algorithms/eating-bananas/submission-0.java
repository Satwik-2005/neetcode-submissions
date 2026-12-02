class Solution {

    private long hoursNeeded(int[] piles, int speed) {
        long hours = 0;

        for(int pile : piles)
            hours += (pile + speed - 1L) / speed;

        return hours;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;

        for(int pile : piles)
            high = Math.max(high, pile);

        int ans = high;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(hoursNeeded(piles, mid) <= h) {
                ans = mid;
                high = mid - 1;
            }
            else
                low = mid + 1;
        }

        return ans;
    }
}