class PrefixTree {

    class TrieNode {
        boolean present;
        TrieNode[] next;
        boolean end;
        
        TrieNode() {
            present = false;
            next = new TrieNode[26];
            end = false;
        }

        public String print() {
            return "present:" + this.present + ",end:" + end;
        }
    }

    TrieNode[] root;

    public PrefixTree() {  
        root = new TrieNode[26];
    }

    public void insert(String word) {
        TrieNode[] root = this.root;
        for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (root[ch-97] == null) {
                root[ch-97] = new TrieNode();
            }
            root[ch-97].present = true;
            if (root[ch-97].next == null) {
                root[ch-97].next = new TrieNode[26];
            }
            if (i==word.length()-1) {
                root[ch-97].end = true;
            }
            root = root[ch-97].next;
        }
    }

    public boolean search(String word) {
        TrieNode[] root = this.root;
        for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (root==null || root[ch-97]==null || !root[ch-97].present) {
                return false;
            }
            if (i==word.length()-1 && !root[ch-97].end) {
                return false;
            }
            root = root[ch-97].next;
        }
        return true;
    }

    public boolean startsWith(String prefix) {
        TrieNode[] root = this.root;
        for(int i=0; i<prefix.length(); i++) {
            char ch = prefix.charAt(i);
            if (root==null || root[ch-97]==null || !root[ch-97].present) {
                return false;
            }
            root = root[ch-97].next;
        }
        return true;
    }
}
