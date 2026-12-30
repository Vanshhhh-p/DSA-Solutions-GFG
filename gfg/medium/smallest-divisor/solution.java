class Solution {
    static int checkSumOfResultOfMid(int[] nums, int divisor) {
            int sum = 0;

            for (int i : nums) {
                sum += (i + divisor - 1) / divisor;
            }

            return sum;
    }
    int smallestDivisor(int[] arr, int k) {
        int low = 1;
                int high = 0;
                for (int i : arr) {
                    high = Math.max (high , i);
                }

                while (low < high) {
                    int mid = low + (high - low) / 2;
                    int n = checkSumOfResultOfMid (arr , mid);
                    if (n > k) low = mid + 1;
                    else high = mid;
                }
                return low;
    }
}