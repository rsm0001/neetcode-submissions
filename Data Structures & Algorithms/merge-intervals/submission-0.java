class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> intvlList = Arrays.asList(intervals);
        intvlList.sort((a, b) -> {
            return((a[0] != b[0]) ? (a[0] - b[0]) : (b[1] - a[1]));
        });

        /*
        for (int i=0; i < intvlList.size(); i++) {
            int[] intvl = intvlList.get(i);
            System.out.println(intvl[0] + " | " + intvl[1]);
        }
        */

        List<int[]> reslist = new ArrayList<>();
        int last = (intvlList.size() - 1), start = -1, finish = -1;
        
        for (int i=0; i < intvlList.size(); i++) {
            int[] intvl = intvlList.get(i);
            if (start < 0) { start = intvl[0]; finish = intvl[1]; }
            if (start != intvl[0]) {
                if (finish < intvl[0]) {
                    reslist.add(new int[] { start, finish });
                    start = intvl[0]; finish = intvl[1];
                } else {
                    if (finish <= intvl[1]) { finish = intvl[1]; }
                }
            }
        }

        if (start >= 0) { reslist.add(new int[] { start, finish }); }
        return reslist.toArray(new int[0][]);
    }
}
