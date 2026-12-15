public class TrieNode {
    TrieNode[] children;
    boolean isWord;

    public TrieNode() {
        this.children = new TrieNode[26];
        this.isWord = false;
    }
}

class PrefixTree {
    TrieNode root;

    public PrefixTree() {
        this.root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = root;

        for(int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if(curr.children[c] == null) {
                curr.children[c] = new TrieNode();
            } 
            curr = curr.children[c];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;

        for(int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if(curr.children[c] == null) {
                return false;
            }
            curr = curr.children[c];
        }
        return curr.isWord;
    }





























    public boolean startsWith(String prefix) {
        TrieNode curr = root;

        for(int i = 0; i < prefix.length(); i++) {
            int c = prefix.charAt(i) - 'a';
            if(curr.children[c] == null) {
                return false;
            }
            curr = curr.children[c];
        }
        return true;
    }
}
