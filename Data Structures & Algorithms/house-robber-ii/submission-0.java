class Solution {
    private int rob(int[] nums, int first, int last) {
        if (last > first) {
            int[] maxsum = new int[4];
            maxsum[0] = maxsum[1] = maxsum[2] = 0;
            for (int i=first; i <= last; i++) {
                maxsum[3] = (nums[i] + Math.max(maxsum[0], maxsum[1]));
                maxsum[0] = maxsum[1]; maxsum[1] = maxsum[2]; maxsum[2] = maxsum[3];
            }
            return Math.max(maxsum[1], maxsum[3]);
        }
        return nums[first];
    }

    public int rob(int[] nums) {
        if (nums.length > 1) {
            int last = (nums.length - 1);
            return Math.max(rob(nums, 0, (last-1)), rob(nums, 1, last));
        }
        return (0 == nums.length) ? 0 : nums[0];
    }
}
