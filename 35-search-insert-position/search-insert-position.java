class Solution {
    public int searchInsert(int[] nums, int target) {
        int lo = 0, hi = nums.length; while (lo < hi) { int m = lo + (hi - lo) / 2; if (nums[m] < target) lo = m + 1; else hi = m; } return lo;
    }
}