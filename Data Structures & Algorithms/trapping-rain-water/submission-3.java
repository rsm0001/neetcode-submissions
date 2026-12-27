class Solution {
    public int trap(int[] height) {
        int l = height.length, r = -1, amount = 0;
        for (int i=1; i < height.length; i++) {
            if (height[i] < height[i-1]) { l = (i-1); break; }
        }
        for (int i=(height.length - 1); i > 0; i--) {
            if (height[i] > height[i-1]) { r = i; break; }
        }
        if (l < r) {
            for (int i=(l+1); i <= r; i++) {
                if (height[i] >= height[l]) {
                    int hgt = Math.min(height[l], height[i]);
                    for (int j=l; j < i; j++) {
                        if (height[j] < hgt) { amount += (hgt - height[j]); }
                    }
                    l = i;
                }
            }
            for (int i=(r-1); i >= l; i--) {
                if (height[i] >= height[r]) {
                    int hgt = Math.min(height[i], height[r]);
                    for (int j=i; j < r; j++) {
                        if (height[j] < hgt) { amount += (hgt - height[j]); }
                    }
                    r = i;
                }
            }
        }
        return amount;
    }
}
