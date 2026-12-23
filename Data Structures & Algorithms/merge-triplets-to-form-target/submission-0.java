class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        Map<String, List<Integer>> map = new HashMap<>();
        for (int i=0; i < triplets.length; i++) {
            int[] triplet = triplets[i];
            for (int j=0; j < 3; j++) {
                String key = (triplet[j] + "_" + j);
                if (! map.containsKey(key)) { map.put(key, new ArrayList<>()); }
                map.get(key).add(i);
            }
        }
        for (int i=0; i < 3; i++) {
            String key = (target[i] + "_" + i);
            if (! map.containsKey(key)) { return false; }
            boolean found = false;
            for (int indx : map.get(key)) {
                int[] triplet = triplets[indx];
                found = true;
                for (int j=0; j < 3; j++) {
                    if (triplet[j] > target[j]) { found = false; break; }
                }
                if (found) { break; }
            }
            if (! found) { return false; }
        }
        return true;
    }
}
