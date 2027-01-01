class TrieNode{
    TrieNode[] children;
    TrieNode(){
        children = new TrieNode[2];
    }
}
class Solution {
    private void insert(int num, int maxBit, TrieNode root){
        TrieNode curr = root;
        for(int bit = maxBit; bit >= 0; bit--){
            int currentBit = (num >> bit) & 1;

            if(curr.children[currentBit] == null){
                curr.children[currentBit] = new TrieNode();
            }

            curr= curr.children[currentBit];
        }
    }

    private int getBestXOR(int num, int maxBit, TrieNode root){
        TrieNode curr = root;
        int xor = 0;
        for(int bit = maxBit; bit >= 0; bit--){
            int currentBit = (num >> bit) & 1;
            int toggledBit = currentBit ^ 1;

            if(curr.children[toggledBit] != null){
                xor |= (1 << bit);
                curr = curr.children[toggledBit];
            }else{
                curr = curr.children[currentBit];
            }
        }
        return xor;
    }
    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        int maxBit = 30;
        TrieNode root = new TrieNode();
        int[] ans = new int[queries.length];
        int[][] tempQueries = new int[queries.length][3];

        for(int i = 0; i < queries.length; i++){
            tempQueries[i][0] = queries[i][1];
            tempQueries[i][1] = queries[i][0];
            tempQueries[i][2] = i;
        }

        Arrays.sort(tempQueries, (a, b) -> Integer.compare(a[0], b[0]));

        int index = 0;
        for(int query[] : tempQueries){
            int m = query[0];
            int x = query[1];
            int originalIndex = query[2];

            while(index < nums.length && nums[index] <= m){
                insert(nums[index], maxBit, root);
                index++;
            }

            if(index == 0){
                ans[originalIndex] = -1;
            }else{
                ans[originalIndex] = getBestXOR(x, maxBit, root);
            }
        }
        return ans;
    }
}
