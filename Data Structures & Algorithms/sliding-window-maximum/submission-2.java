class Solution {
    private record Pair(int indx, int num) implements Comparable<Pair> {
        public int compareTo(Pair other) { return Integer.compare(other.num, num); }
    }

    private class Window {
        private final int windowLen, nums[];
        private int right;
        private final Queue<Pair> pq = new PriorityQueue<>();

        public Window(int[] nums, int k) {
            this.nums = nums; windowLen = k;
            right = (k - 2);
            for (int i=0; i <= right; i++) {
                pq.offer(new Pair(i, nums[i]));
            }
        }

        public boolean canShift() { return((right + 1) < nums.length); }

        public int shift() {
            pq.offer(new Pair(++right, nums[right]));
            int indx = -1, windowMax = Integer.MIN_VALUE;
            while (indx < (right - windowLen + 1)) {
                Pair pair = pq.peek(); indx = pair.indx;
                if (indx > (right - windowLen)) {
                    windowMax = pair.num;
                } else { pq.poll(); }
            }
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