class TrieNode {
    TrieNode[] children;
    boolean isWord;

    public TrieNode() {
        this.children = new TrieNode[26];
        this.isWord = false;
    }
}

class WordDictionary {
    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for (int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if (curr.children[c] == null) {
                curr.children[c] = new TrieNode();
            }
            curr = curr.children[c];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode root, String word, int index) {
        TrieNode curr = root;

        for(int i = index; i < word.length(); i++) {
            if(word.charAt(i) == '.') {
                // going through the child nodes if we see '.'
                for(TrieNode child : curr.children) {
                    if(child != null && dfs(child, word, i + 1)) {
                        return true;
                    }
                }
                return false;
            } else {
                int c = word.charAt(i) - 'a';

                if(curr.children[c] == null) {
                    return false;
                }
                curr = curr.children[c];
            }
        }
        return curr.isWord;
    }
}
