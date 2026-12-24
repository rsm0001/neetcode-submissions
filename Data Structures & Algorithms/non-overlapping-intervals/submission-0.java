class Solution {
    // need to study this problem later at leisure
    // check various possible ways to solve (6 in total)
    // here we are using method 6 (greedy - sort by end) as described
    public int eraseOverlapIntervals(int[][] intervals) {
        if (0 == intervals.length) { return 0; }
        int count = 0;

        Arrays.sort(intervals, (a, b) -> {
            return ((a[1] == b[1]) ? (b[0] - a[0]) : (a[1] - b[1]));
        });

        /*
        for (int[] intvl : intervals) {
            System.out.println(intvl[0] + " | " + intvl[1]);
        }
        */

        int start = intervals[0][0], finish = intervals[0][1]; count++;
        for (int i=1; i < intervals.length; i++) {
            if (finish < intervals[i][1]) {
                if (intervals[i][0] >= finish) {
                    start = intervals[i][0]; finish = intervals[i][1]; count++;
                }
            }
        }

        return (intervals.length - count);
    }
}
