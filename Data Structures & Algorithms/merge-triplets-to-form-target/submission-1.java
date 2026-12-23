class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        for (int i = 0; i < 3; i++) {
            boolean found = false;
            for (int[] t : triplets) {
                if (t[i] == target[i] && t[0] <= target[0]
                    && t[1] <= target[1] && t[2] <= target[2]) {
                    found = true;
                    break;
                }
            }
            if (!found) return false;
        }
        return true;
    }
}
