class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int maxarea = 0;

        while(l < r && r < heights.length) {
            maxarea = Math.max(maxarea, Math.min(heights[l],heights[r]) * (r - l));

            if (heights[l] <= heights[r]) {
                l++;
            } else {
                r--;
            }
        }

        return maxarea;
    }
}
