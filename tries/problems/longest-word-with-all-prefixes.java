class TrieNode{
    TrieNode[] children;
    boolean isEnd;
    TrieNode(){
        children= new TrieNode[26];
        isEnd = false;
    }
}
class Solution {
    private int getIndex(char c){
        return c - 'a';
    }
    private void insert(TrieNode root, String word){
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
    private boolean hasAllPrefixes(TrieNode root, String word){
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            int index = getIndex(ch);
            if(curr.children[index] == null){
                return false;
            }
            curr = curr.children[index];
            if(!curr.isEnd){
                return false;
            }
        }
        return true;
    }

    public String completeString(List<String> nums) {
        TrieNode root = new TrieNode();

        for(String word : nums){
            insert(root, word);
        }
        String ans = "";
        for(String word : nums){
            if(hasAllPrefixes(root, word)){
                if((ans.length() < word.length()) || (ans.length == word.length && ans.compareTo(word)> 0)){
                    ans = word;
                }
            }
        }
        return ans.isEmpty()? "None": ans;
    }
}
