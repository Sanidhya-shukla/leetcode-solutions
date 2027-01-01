class Solution {
    public int dominantIndex(int[] nums) {
        int n = nums.length;
        int maxVal = -1;
        int maxIndex = -1;
        for (int i = 0; i < n; i++) {
            if (nums[i] > maxVal) {
                maxVal = nums[i];
                maxIndex = i;
            }
        }
        for (int i = 0; i < n; i++) {
            if (i != maxIndex && maxVal < 2 * nums[i]) {
                return -1;
            }
        }
        return maxIndex;
    }
}