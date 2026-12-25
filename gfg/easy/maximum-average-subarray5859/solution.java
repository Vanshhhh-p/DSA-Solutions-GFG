class Solution {
    public int findMaxAverage(List<Integer> arr, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) sum += arr.get(i);
        
        int maxSum = sum;
        int startingIndex = 0;
        int endingIndex = k;
        int i = 0;
        
        while (endingIndex < arr.size()) {
            
            sum -= arr.get(startingIndex);
            startingIndex++;
            
            sum += arr.get(endingIndex);
            endingIndex++;
            
            // maxSum = Math.max (maxSum , sum);
            if (maxSum < sum) {
                maxSum = sum;
                i = startingIndex;
            }
            
        }
        
        return i;
    }
}