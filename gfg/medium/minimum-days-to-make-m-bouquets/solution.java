class Solution {

    static int numberOfDaysRequired(int[] arr, int mid, int k) {
        int numberOfBouquets = 0;
        int count = 0;

        for (int i : arr) {
            if (i <= mid) {
                count++;
            } else {
                count = 0;
            }

            if (count == k) {
                numberOfBouquets++;
                count = 0;
            }
        }

        return numberOfBouquets;
    }

    public int minDaysBloom(int[] arr, int k, int m) {

        if ((long) arr.length < (long) k * m) {
            return -1;
        }

        int low = 0;
        int high = 0;

        for (int i : arr) {
            high = Math.max(high, i);
        }

        int minDays = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int n = numberOfDaysRequired(arr, mid, k);

            if (n >= m) {
                minDays = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return minDays;
    }
}
