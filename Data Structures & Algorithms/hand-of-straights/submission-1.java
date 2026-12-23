class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if ((hand.length > 0) && (groupSize > 0) && (0 == (hand.length % groupSize))) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int val : hand) {
                if (! map.containsKey(val)) { map.put(val, 0); }
                map.put(val, (map.get(val) + 1));
            }
            
            int[] keys = map.keySet().stream().
                    mapToInt(Integer::intValue).sorted().toArray();
            int pos = 0;

            while (pos < keys.length) {
                int start = keys[pos];
                if (map.get(start) < 1) { pos++; }
                else {
                    for (int i=0; i < groupSize; i++) {
                        int key = (start + i);
                        int val = map.getOrDefault(key, 0);
                        if (val < 1) { return false; }
                        map.put(key, (val - 1));
                    }
                }
            }

            return true;
        }
        return false;
    }
}
