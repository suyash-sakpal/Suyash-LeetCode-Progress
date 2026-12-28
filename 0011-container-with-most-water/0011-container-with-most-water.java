
class Solution {
    public int maxArea(int[] heights) {

        int left = 0;
        int right = heights.length - 1;

        int maxArea = 0;

        while(left < right) {

            // Calculate width
            int width = right - left;

            // Find the shorter height
            int height = Math.min(heights[left], heights[right]);

            // Calculate current area
            int area = width * height;

            // Update maximum area
            maxArea = Math.max(maxArea, area);

            // Move the pointer with smaller height
            if(heights[left] < heights[right]) {
                left++;
            }
            else {
                right--;
            }
        }

        return maxArea;
    }
}
