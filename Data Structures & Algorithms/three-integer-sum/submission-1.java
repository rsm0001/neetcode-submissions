class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> reslist = new ArrayList<>();
        if (nums.length >= 3) {
            for (int i=0; i < (nums.length - 2); i++) {
                if ((0 == i) || (nums[i-1] != nums[i])) {
                    for (int j=(i+1); j < (nums.length - 1); j++) {
                        if ((j == (i+1)) || (nums[j] != nums[j-1])) {
                            int sum = (nums[i] + nums[j]);
                            int ptr = (nums.length - 1);
                            while (ptr > j) {
                                if (0 == (nums[ptr] + sum)) {
                                    reslist.add(List.of(nums[i], nums[j], nums[ptr]));
                                    break;
                                } else {
                                    if ((nums[ptr] + sum) < 0) { break; }
                                }
                                ptr--;
                            }
                        }
                    }
                }
            }
        }
        return reslist;
    }
}
