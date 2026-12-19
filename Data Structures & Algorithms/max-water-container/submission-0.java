class Solution {
    public int maxArea(int[] heights) {
        int i=0, j=heights.length-1, maxArea = 0;
        while(i<j) {
            int area = getArea(heights, i, j);
            maxArea = Math.max(maxArea, area);
            if (heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }
        }
        return maxArea;
    }

    public int getArea(int[] heights, int i, int j) {
        int width = j-i;
        int height = Math.min(heights[i], heights[j]);
        return height*width;
    }
}
