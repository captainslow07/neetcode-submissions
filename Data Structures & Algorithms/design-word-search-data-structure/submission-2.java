class WordDictionary {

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

    public WordDictionary() {
        root = new TrieNode[26];
    }

    public void addWord(String word) {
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
        /*for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (ch!='.') {
                if (root==null || root[ch-97]==null || !root[ch-97].present) {
                    return false;
                }
                if (i==word.length()-1 && !root[ch-97].end) {
                    return false;
                }
                root = root[ch-97].next;
            } else {

            } 
            
        }
        return true;*/
        return searchHelper(word, 0, root);
    }

    private boolean searchHelper(String word, int pos, TrieNode[] root) {
        char ch = word.charAt(pos);
        if (pos == word.length()-1) {
            if (ch=='.') {
                for(int i=0; i<root.length; i++) {
                    if (root!=null && root[i]!=null && root[i].end) {
                        return true;
                    }
                }
                return false;
            }
            if (root!= null && root[ch-97]!=null) {
                return root[ch-97].end;
            } 
            return false;
        }
        boolean res = false;
        if (ch!='.') {
            if (root==null || root[ch-97]==null || !root[ch-97].present) {
                return false;
            }
            if (pos==word.length()-1 && !root[ch-97].end) {
                return false;
            }
            root = root[ch-97].next;
            return searchHelper(word, pos+1, root);
        } else {
            for(int i=0; i<root.length; i++) {
                if (root!=null && root[i]!=null && root[i].present) {
                    res = res || searchHelper(word, pos+1, root[i].next);
                }
            }
            return res;
        }
    }
}
