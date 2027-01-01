class Solution {
    private class Window {
        private final Map<Character, Integer> need = new HashMap<>();
        private final Map<Character, Integer> have = new HashMap<>();
        private final char[] slist;
        private int left = 0, right = -1, minlen = -1, minleft = -1, minright = -1;

        public Window(String s, String t) {
            slist = s.toCharArray();
            minlen = (slist.length + 1); minleft = 0; minright = (minlen - 2);
            for (int i=0; i < t.length(); i++) {
                char ch = t.charAt(i);
                need.put(ch, (need.getOrDefault(ch, 0) + 1));
            }
        }

        public boolean canExpand() { return((right + 1) < slist.length); }

        public boolean canShrink() { return(left < right); }

        private boolean haveEqualsNeed() {
            for (char ch : need.keySet()) {
                if (need.get(ch) > have.getOrDefault(ch, 0)) { return false; }
            }
            return true;
        }

        public boolean expand() {
            char ch = slist[++right];
            if (need.containsKey(ch)) {
                have.put(ch, (have.getOrDefault(ch, 0) + 1));
            }
            if (haveEqualsNeed()) {
                if (need.containsKey(ch)) {
                    if ((right - left + 1) < minlen) {
                        minlen = (right - left + 1); minleft = left; minright = right;
                    }
                }
                return true;
            }
            return false;
        }

        public boolean shrink() {
            char ch = slist[left++];
            if (need.containsKey(ch)) {
                have.put(ch, (have.getOrDefault(ch, 0) - 1));
            }
            if (haveEqualsNeed()) {
                if ((right - left + 1) < minlen) {
                    minlen = (right - left + 1); minleft = left; minright = right;
                }
                return true;
            }
            return false;
        }

        public String toString() {
            if (minlen <= slist.length) {
                return new String(slist, minleft, (minright - minleft + 1));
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
