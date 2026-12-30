class TrieNode{
    TrieNode[] children;
    TrieNode(){
        children = new TrieNode[26];
    }
}
class Solution {
    public int countDistinctSubstring(String s) {
        TrieNode root = new TrieNode();

        int ans = 1; // for empty substring

        for(int start = 0; start < s.length(); start++){
            TrieNode curr = root;
            for(int end = start; end < s.length; end++){
                int index = s.charAt(end) - 'a';
                if(curr.children[index] == null){
                    curr.children[index] = new TrieNode();
                    ans++;
                }
                curr = curr.children[index];
            }
        }
        return ans;
    }
}
