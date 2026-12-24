class Solution {
    public int longestSubstr(String s, int k) {
        int[] freq = new int[26];
        int maxFreq = 0;
        int maxWindowSize = 0;
        
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right)- 'A']++;
            
            maxFreq = Math.max (maxFreq , freq[s.charAt(right)- 'A']);
            
            int windowLength = right - left + 1;
            if (windowLength - maxFreq > k) {
                freq[s.charAt(left)- 'A']--;
                left++;
            }
            windowLength = right - left + 1;;
            maxWindowSize = Math.max(windowLength ,maxWindowSize );
        }
        return maxWindowSize;
    }
}
