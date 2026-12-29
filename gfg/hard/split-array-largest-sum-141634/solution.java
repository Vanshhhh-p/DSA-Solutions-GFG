class Solution {
    static int numberOfSubArrayWithMaximumSum (int[] arr , int mid) {
        int count = 1;
        int sum = 0;
        
        for (int i : arr) {
            if (sum + i > mid) {
                sum = i;
                count++;
            }
            else sum += i;
        }
        return count;
    }
    public int splitArray(int[] arr, int k) {
        int low = 0;
        int high = 0;
        for (int i : arr) {
            high += i;
            low = Math.max(low , i);
        }
        
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            int n = numberOfSubArrayWithMaximumSum (arr , mid);
            if (n > k) {
                low = mid + 1;
            }
            else {
                high = mid;
            }
        }
        return low;
    }
};