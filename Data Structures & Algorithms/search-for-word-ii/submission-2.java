class Solution {
    class Node {
        public final Node[] children = new Node[26];
        private int wordIndex = -1;

        public void insert(String word, int indx) {
            Node node = this;
            for (int i=0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (null == node.children[ch-'a']) {
                    node.children[ch-'a'] = new Node();
                }
                node = node.children[ch-'a'];
            }
            node.wordIndex = indx;
            return;
        }

        public int search(char ch) {
            if (null == children[ch-'a']) { return Integer.MIN_VALUE; }
            return children[ch-'a'].wordIndex;
        }

        public Node getChild(char ch) {
            return children[ch-'a'];
        }

        public void resetEowMarker() {
            wordIndex = -1;
        }
    }

    class WordDictionary {
        private final Node root;

        public WordDictionary() {
            root = new Node();
        }

        public Node getRoot() { return root; }

        public void addWord(String word, int indx) {
            root.insert(word, indx);
            return;
        }
    }

    private void dfs(char[][] board, int row, int col, boolean[][] visited,
    Node node, String[] words, List<String> reslist) {
        if ((row >= 0) && (row < board.length) && (col >= 0) && (col < board[0].length) && (! visited[row][col])) {
            visited[row][col] = true;
            int indx = node.search(board[row][col]);
            if (indx > Integer.MIN_VALUE) {
                Node child = node.getChild(board[row][col]);
                if (indx >= 0) {
                    reslist.add(words[indx]); child.resetEowMarker();
                }
                dfs(board, (row-1), col, visited, child, words, reslist);
                dfs(board, (row+1), col, visited, child, words, reslist);
                dfs(board, row, (col-1), visited, child, words, reslist);
                dfs(board, row, (col+1), visited, child, words, reslist);
            }
            visited[row][col] = false;
        }
        return;
    }

    public List<String> findWords(char[][] board, String[] words) {
        WordDictionary dictionary = new WordDictionary();
        for (int i=0; i < words.length; i++) {
            dictionary.addWord(words[i], i);
        }

        List<String> reslist = new ArrayList<>();
        Node root = dictionary.getRoot();
        int rows = board.length, cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int row=0; row < rows; row++) {
            for (int col=0; col < cols; col++) {               
                dfs(board, row, col, visited, root, words, reslist);
            }
        }

        return reslist;
    }
}
