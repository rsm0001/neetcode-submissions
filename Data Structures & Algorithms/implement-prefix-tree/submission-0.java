class PrefixTree {
    class Node {
        public final Character val;
        public final Node[] children = new Node[26];
        private boolean isEndOfWord = false;

        public Node(Character c) { val = c; }
        public boolean isRoot() { return (null == val); }

        public void insert(String word, int pos) {
            char ch = word.charAt(pos);
            if (null == children[ch-'a']) { children[ch-'a'] = new Node(ch); }
            pos++;
            if (pos == word.length()) { children[ch-'a'].isEndOfWord = true; }
            else children[ch-'a'].insert(word, pos);
            return;
        }

        public boolean search(String word, int pos, boolean isPrefix) {
            char ch = word.charAt(pos);
            if (null == children[ch-'a']) { return false; }
            pos++;
            if (pos == word.length()) {
                if (isPrefix) { return true; }
                return children[ch-'a'].isEndOfWord;
            } else { return children[ch-'a'].search(word, pos, isPrefix); }
        }
    }

    private final Node root;

    public PrefixTree() {
         root = new Node(null);
    }

    public void insert(String word) {
        root.insert(word, 0);
        return;
    }

    public boolean search(String word) {
        return root.search(word, 0, false);
    }

    public boolean startsWith(String prefix) {
        return root.search(prefix, 0, true);
    }
}
