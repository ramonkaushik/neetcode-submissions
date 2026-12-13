class TrieNode {
    TrieNode[] children;
    boolean endOfWord;

    public TrieNode() {
        this.children = new TrieNode[26];
        this.endOfWord = false;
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
        curr.endOfWord = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;

        for(int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            
            // Is the next the letter in the prefix tree? 
            if(curr.children[c] == null) {
                // assigning curr to next trienode it should verify
                return false;
            }
            curr = curr.children[c];
        }
        return curr.endOfWord;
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
