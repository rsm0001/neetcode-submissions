class Solution {
    private class Window {
        private final Map<Character, Integer> need = new HashMap<>();
        private final Map<Character, Integer> have = new HashMap<>();
        private final char[] slist;
        private final int tlen;
        private int left = 0, right = -1, minlen, minleft;
        private boolean found = false;
        private char lastDropped = ' ';

        public Window(String s, String t) {
            slist = s.toCharArray(); tlen = t.length();
            minlen = (slist.length + 1); minleft = 0;
            for (int i=0; i < t.length(); i++) {
                char ch = t.charAt(i);
                need.put(ch, (need.getOrDefault(ch, 0) + 1));
            }
        }

        public boolean canExpand() { return((right + 1) < slist.length); }

        public boolean canShrink() { return((right-left) >= tlen); }

        private boolean haveEqualsNeed() {
            if (found) {
                if (need.containsKey(lastDropped) && (need.get(lastDropped) > have.get(lastDropped))) {
                    return false;
                } 
            } else {
                for (char ch : need.keySet()) {
                    if (need.get(ch) > have.getOrDefault(ch, 0)) { return false; }
                }
                found = true;
            }
            return true;
        }

        private boolean recordIfShorter() {
            if (haveEqualsNeed()) {
                if ((right - left + 1) < minlen) {
                    minlen = (right - left + 1); minleft = left;
                }
                return true;
            }
            return false;
        }

        public boolean expand() {
            char ch = slist[++right];
            if (need.containsKey(ch)) {
                have.put(ch, (have.getOrDefault(ch, 0) + 1));
            }
            return recordIfShorter();
        }

        public boolean shrink() {
            char ch = slist[left++];
            if (need.containsKey(ch)) {
                have.put(ch, (have.getOrDefault(ch, 0) - 1));
            }
            lastDropped = ch;
            return recordIfShorter();
        }

        public String toString() {
            if (minlen <= slist.length) {
                return new String(slist, minleft, minlen);
            }
            return "";
        }
    }

    public String minWindow(String s, String t) {
        Window window = new Window(s, t);
        while (window.canExpand()) {
            if (window.expand()) {
                while (window.canShrink()) {
                    if (! window.shrink()) { break; }
                }
            }
        }
        return window.toString();
    }
}
