
class Solution {
    public int[] plusOne(int[] digits) {

        int n = digits.length;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = digits[i];
        }

        for (int i = n - 1; i >= 0; i--) {

            if (result[i] < 9) {
                result[i]++;
                return result;
            }

            result[i] = 0;
        }

        int[] newResult = new int[n + 1];
        newResult[0] = 1;

        return newResult;
    }
}
