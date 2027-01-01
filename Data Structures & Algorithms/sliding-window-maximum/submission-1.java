class Solution {
    private class Window {
        private final int windowLen, nums[];
        private int left, right;
        private final Queue<Integer> pq;

        public Window(int[] nums, int k) {
            this.pq = new PriorityQueue<>(Collections.reverseOrder());
            this.nums = nums; windowLen = k;
            left = 0; right = (k - 2);
            for (int i=left; i <= right; i++) {
                pq.offer(nums[i]);
            }
        }

        public boolean canShift() { return((right + 1) < nums.length); }

        public int shift() {
            pq.offer(nums[++right]);
            int windowMax = pq.peek();
            pq.remove(nums[left++]);
            return windowMax;
        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        int i = 0, maxarr[] = new int[nums.length - k + 1];
        Window window = new Window(nums, k);
        while (window.canShift()) {
            maxarr[i++] = window.shift();
        }
        return maxarr;
    }
}