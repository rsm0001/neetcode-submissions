class PrefixTree {
    // Implementing the iterative version of insert and search
    class Node {
        public final Node[] children = new Node[26];
        private boolean isEndOfWord = false;

        public void insert(String word) {
            Node node = this;
            for (int i=0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (null == node.children[ch-'a']) {
                    node.children[ch-'a'] = new Node();
                }
                node = node.children[ch-'a'];
            }
            node.isEndOfWord = true;
            return;
        }

        public boolean search(String word, boolean isPrefix) {
            Node node = this;
            for (int i=0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (null == node.children[ch-'a']) { return false; }
                node = node.children[ch-'a'];
            }
            return isPrefix ? true : node.isEndOfWord;
        }
    }

    private final Node root;

    public PrefixTree() {
         root = new Node();
    }

    public void insert(String word) {
        root.insert(word);
        return;
    }

    public boolean search(String word) {
        if (word.isEmpty()) { return true; }
        return root.search(word, false);
    }

    public boolean startsWith(String prefix) {
        if (prefix.isEmpty()) { return true; }
        return root.search(prefix, true);
    }
}
