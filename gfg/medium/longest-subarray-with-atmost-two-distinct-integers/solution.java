class Solution {
    public int totalElements(int[] arr) {
        Map <Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int maxSubarray = 0;
        
        for (int right = 0; right < arr.length; right++) {
            int currCount = basket.getOrDefault(arr[right] , 0);
            basket.put(arr[right] , currCount + 1);
            
            while (basket.size() > 2) {
                int numCount = basket.get(arr[left]);
                if (numCount == 1) basket.remove(arr[left]);
                else basket.put(arr[left] , numCount - 1);
                
                left++;
            }
            maxSubarray = Math.max(maxSubarray , right - left + 1);
        }
        return maxSubarray;
    }
}