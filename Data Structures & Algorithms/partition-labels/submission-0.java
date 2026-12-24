class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, List<Integer>> map = new HashMap<>();
        List<Integer> reslist = new ArrayList<>();
        for (int i=0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (! map.containsKey(ch)) { map.put(ch, new ArrayList<>()); }
            map.get(ch).add(i);
        }
        int start = -1, finish = -1;
        for (int i=0; i < s.length(); i++) {
            char ch = s.charAt(i); List<Integer> chlist = map.get(ch);
            if (chlist.isEmpty()) { continue; }
            int last = chlist.get(chlist.size() - 1);
            chlist.clear();
            if (start < 0) {
                start = i; finish = Math.max(finish, last);
            } if (i > finish) {
                reslist.add(finish - start + 1);
                start = i; finish = last;
            } else {
                finish = Math.max(finish, last);
            }
        }
        if (finish >= 0) { reslist.add(finish - start + 1); }
        return reslist;
    }
}
