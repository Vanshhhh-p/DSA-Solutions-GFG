class Solution {
    static boolean itCanEat (int[] arr, int h , int speed) {
        int hours = 0;
        for (int i : arr) {
            hours += (int) Math.ceil((double) i / speed);
        }
        return hours <= h;
    }
    public int kokoEat(int[] arr, int k) {
        int minSpeed = 1;
        int maxSpeed = Integer.MIN_VALUE;
        
        for (int i : arr) {
            maxSpeed = Math.max(maxSpeed , i);
        }
        
        while (minSpeed < maxSpeed) {
            int mid = minSpeed + (maxSpeed - minSpeed) / 2;
            if (itCanEat (arr , k , mid)) {
                maxSpeed = mid;
            }
            else minSpeed = mid + 1;
        }
        return minSpeed;
    }
}
