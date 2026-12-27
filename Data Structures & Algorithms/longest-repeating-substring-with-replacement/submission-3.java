public class Solution {
    public int characterReplacement(String s, int k) {
        Set<Character> cset = new HashSet<>();
        for (int i=0; i < s.length(); i++) { cset.add(s.charAt(i)); }

        int maxlen = 0;

        for (char ch : cset) {
            int l = 0, need = 0;
            for (int r=0; r < s.length(); r++) {
                if (s.charAt(r) != ch) { need++; }
                if (need > k) {
                    while (ch == s.charAt(l)) { l++; }
                    l++; need--;
                }
                maxlen = Math.max(maxlen, (r - l + 1));
            }
        }

        return maxlen;
    }
}