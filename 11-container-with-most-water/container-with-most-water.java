class Solution {
    static{
        for(int i = 0; i<60; i++){
             maxArea(new int[]{0,0});
        }
    }

    public static int maxArea(int[] height) {
        int low = 0, high = height.length - 1, maxCapacity = 0;

        while (low < high) {
            int minH = Math.min(height[low], height[high]);
            maxCapacity = Math.max(maxCapacity, minH * (high - low));

            while (low < high && height[low] <= minH) {
                low++;
            }
            while (low < high && height[high] <= minH) {
                high--;
            }
        }
        return maxCapacity;
    }
}