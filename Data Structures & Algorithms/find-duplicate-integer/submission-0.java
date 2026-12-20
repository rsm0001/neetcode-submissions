class Solution {
    public int findDuplicate(int[] nums) {
        int dup = -1;
        int[] nums1 = new int[nums.length];
        for (int i=0; i < nums.length; i++) {
            if (nums1[nums[i]] == nums[i]) { dup = nums[i]; break; }
            nums1[nums[i]] = nums[i];
        }
        return dup;
    }
}
