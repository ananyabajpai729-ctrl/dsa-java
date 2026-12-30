class TrieNode{
    TrieNode[] children;
    boolean isEnd;

    TrieNode(){
        children = new TrieNode[26];
        isEnd = false;
    }
}
class Trie {
    private TrieNode root;
    public Trie() {
        root = new TrieNode();
    }
    
    private int getIndex(char c){
        return c - 'a';
    }
    public void insert(String word) {
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            int index = getIndex(ch);
            if(curr.children[index] == null){
                curr.children[index] = new TrieNode();
            }
            curr = curr.children[index];
        }
        curr.isEnd = true;
    }
    
    public boolean search(String word) {
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            int index = getIndex(ch);
            if(curr.children[index] == null){
                return false;
            }
            curr= curr.children[index];
        }
        return curr.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        TrieNode curr = root;
        for(char ch : prefix.toCharArray()){
            int index = getIndex(ch);
            if(curr.children[index] == null){
                return false;
            }
            curr= curr.children[index];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
