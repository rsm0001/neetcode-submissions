class Solution {
    private int computeArea(int[] hts, int l, int r) {
        return((r - l) * Math.min(hts[l], hts[r]));
    }

    public int maxArea(int[] heights) {
        int mxarea = 0, l = 0, r = (heights.length - 1);
        while (l < r) {
            mxarea = Math.max(mxarea, computeArea(heights, l, r));
            if (heights[l] < heights[r]) { l++; }
            else { r--; }
        }
        return mxarea;
    }
}
