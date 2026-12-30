class TrieNode{
    TrieNode[] children;
    int endsHere;
    int includedIn;
    TrieNode(){
        children = new TrieNode[26];
        endsHere= 0;
        includedIn = 0;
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
            curr.includedIn +=1;
        } 
        curr.endsHere+=1;
    }

    public int countWordsEqualTo(String word) {
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            int index = getIndex(ch);
            if(curr.children[index] == null){
                return 0;
            }
            curr = curr.children[index];
        }
        return curr.endsHere;
    }

    public int countWordsStartingWith(String prefix) {
        TrieNode curr = root;
        for(char ch : prefix.toCharArray()){
            int index = getIndex(ch);
            if(curr.children[index] == null){
                return 0;
            }
            curr = curr.children[index];
        }
        return curr.includedIn;
    }

    public void erase(String word) {
        if(countWordsEqualTo(word) == 0){
            return;
        }
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            int index = getIndex(ch);
            curr = curr.children[index];
            curr.includedIn-=1;
        }

        curr.endsHere -=1;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * int param_2 = obj.countWordsEqualTo(word);
 * int param_3 = obj.countWordsStartingWith(prefix);
 * obj.erase(word);
 */
