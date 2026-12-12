class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int len1 = str1.length();
        int len2 = str2.length();
        int minLen = Math.min(len1, len2);
        for (int i = minLen; i >= 1; i--) {

            String x = str1.substring(0, i);

            if (str1.equals(x.repeat(len1 / i)) &&
                str2.equals(x.repeat(len2 / i))) {

                return x;
            }
        }
        return "";
    }
}