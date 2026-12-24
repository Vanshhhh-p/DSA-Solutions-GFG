class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        int minWindow = Integer.MAX_VALUE;
        int currSum = 0;
        
        int i = 0;
        int j = 0;
        
        while (j < arr.length) {
            currSum += arr[j];
            j++;
            
            while (currSum > x) {
                int currWindow = j - i;
                minWindow = Math.min(currWindow , minWindow);
                
                currSum -= arr[i];
                i++;
            }
        }
        
        return minWindow == Integer.MAX_VALUE ? 0 : minWindow;
    }
}