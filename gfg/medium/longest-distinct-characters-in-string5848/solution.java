class Solution {
    public int longestUniqueSubstr(String s) {
        HashSet<Character> st = new HashSet<>();
        int left = 0;
        int max = 0;
        
        for (int i = 0; i < s.length(); i++) {
            while (st.contains(s.charAt(i))) {
                st.remove(s.charAt(left));
                left++;
            }
            
            st.add(s.charAt(i));
            max = Math.max(max , i - left + 1);
        }
        
        return max;
    }
}