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

            for (int pos=0; pos < keys.length; pos++) {
                int key = keys[pos];
                int minval = map.getOrDefault(key, 0);
                map.put(key, 0);
                if (minval > 0) {
                    for (int i=1; i < groupSize; i++) {
                        int val = map.getOrDefault(++key, 0);
                        if (val < minval) { return false; }
                        map.put(key, (val - minval));
                    }
                }
            }

            return true;
        }
        return false;
    }
}
