class Solution {

    private int calculateSubarray(int[] nums, int mid) {
        int n = nums.length;
        int sum = 0;
        int candidate = 1;

        for(int i=0;i<n;i++) {
            if(sum + nums[i] <= mid)
                sum += nums[i];

            else {
                candidate += 1;
                sum = nums[i];
            }
        }

        return candidate;
    }

    private int max(int[] nums) {
        int max = Integer.MIN_VALUE;

        for(int ele : nums)
            max = Math.max(max, ele);

        return max;
    }

    private int sum(int[] nums) {
        int sum = 0;

        for(int num : nums)
            sum += num;

        return sum;
    }

    public int splitArray(int[] nums, int k) {
        int n = nums.length;

        int low = max(nums);
        int high = sum(nums);
        int ans = -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(calculateSubarray(nums, mid) > k)
                low = mid + 1;

            else {
                ans = mid;
                high = mid - 1;
            }
        }

        return ans;
    }
}