class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;

        int left = 0;
        int right = 0;
        int minLength = (int) 1e9;
        int sum = 0;

        while(right < n) {
            sum += nums[right];

            while(sum >= target) {
                minLength = Math.min(right - left + 1, minLength);
                sum -= nums[left];
                left += 1;
                // if(sum >= target) 
            }

            right += 1;
        }

        return (minLength == (int) 1e9) ? 0 : minLength;
    }
}