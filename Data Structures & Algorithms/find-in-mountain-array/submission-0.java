/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
class Solution {

    private int findPeak(MountainArray arr, int n) {
        int low = 0;
        int high = n - 1;

        while(low < high) {
            int mid = low + (high - low) / 2;

            if(arr.get(mid) < arr.get(mid + 1))
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }

    private int searchAscending(MountainArray arr, int low, int high, int target) {
        while(low <= high) {
            int mid = low + (high - low) / 2;
            int value = arr.get(mid);

            if(value == target)
                return mid;
            else if(value < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    private int searchDescending(MountainArray arr, int low, int high, int target) {
        while(low <= high) {
            int mid = low + (high - low) / 2;
            int value = arr.get(mid);

            if(value == target)
                return mid;
            else if(value > target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();

        int peak = findPeak(mountainArr, n);

        int ans = searchAscending(mountainArr, 0, peak, target);

        if(ans != -1)
            return ans;

        return searchDescending(mountainArr, peak + 1, n - 1, target);
    }
}