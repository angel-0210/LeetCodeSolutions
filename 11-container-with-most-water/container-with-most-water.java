class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int hLeft = height[left];
            int hRight = height[right];
            int minHeight = Math.min(hLeft, hRight);
            

            int area = (right - left) * minHeight;
            if (area > maxWater) {
                maxWater = area;
            }

            while (left < right && height[left] <= minHeight) {
                left++;
            }
            while (left < right && height[right] <= minHeight) {
                right--;
            }
        }

        return maxWater;
    }
}