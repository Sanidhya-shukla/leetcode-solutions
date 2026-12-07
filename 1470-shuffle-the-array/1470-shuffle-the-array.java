class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] x = new int[n];
        int[] y = new int[n];
        int[] result = new int[2*n];
        int a = 0, b = 0;
        for (int i = 0; i < n; i++) {
            x[i] = nums[i];
        }
        for (int i = n; i < 2*n; i++) {
            y[i-n] = nums[i];
        }
        for (int i = 0; i < 2*n; i++) {
            if (i % 2 == 0) {
                result[i] = x[a++];
            }
            else {
                result[i] = y[b++];
            }
        }
        return result;
    }
}