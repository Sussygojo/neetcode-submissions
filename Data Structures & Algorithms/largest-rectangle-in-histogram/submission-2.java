class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        if(heights.length == 1){
            return heights[0];
        }
        for(int i=0; i < heights.length; i++){
            int width = moveRight(heights, i) - moveLeft(heights,i) + 1;
            int height = heights[i];
            int area = width * height;
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
    }
    public int moveLeft(int[] heights, int pos) {
        int left = pos - 1;
        while (left >= 0 && heights[left] >= heights[pos]) {
            left--;
        }
        return left + 1;
    }
    public int moveRight(int[] heights, int pos) {
        int right = pos + 1;
        while (right < heights.length && heights[right] >= heights[pos]) {
            right++;
        }
        return right - 1;
    }

}
