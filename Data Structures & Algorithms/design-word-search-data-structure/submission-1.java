class WordDictionary {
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

        public boolean search(String word, int pos) {
            if (pos < word.length()) {
                char ch = word.charAt(pos);
                if ('.' == ch) {
                    for (int i=0; i < children.length; i++) {
                        if ((children[i] != null) && children[i].search(word, (pos+1))) { return true; }
                    }
                    return false;
                } else {
                    if (null == children[ch-'a']) { return false; }
                    return children[ch-'a'].search(word, (pos+1));
                }
            }
            return isEndOfWord;
        }
    }

    private final Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        root.insert(word);
        return;
    }

    public boolean search(String word) {
        return root.search(word, 0);
    }
}