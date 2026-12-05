
class Solution {
    public String removeUtil(String s) {

        StringBuilder sb = new StringBuilder();
        int i = 0;

        while (i < s.length()) {
            int j = i;

            while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                j++;
            }

            if (j - i == 1) {
                sb.append(s.charAt(i));
            }

            i = j;
        }

        String result = sb.toString();

        if (result.length() == s.length()) {
            return result;
        }

        return removeUtil(result);
    }
}
