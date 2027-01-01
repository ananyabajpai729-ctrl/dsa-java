class TrieNode{
    TrieNode[] children;
    TrieNode(){
        children = new TrieNode[2];
    }
}
class Solution {
    private int getMaxBit(int[] nums){
        int maxNum = nums[0];
        for(int num : nums){
            if(num > maxNum){
                maxNum = num;
            }
        }
        if(maxNum == 0) return 0;
        return (int)(Math.log(maxNum)/Math.log(2));
    }

    private void insertNum(int num, int maxBit, TrieNode root){
        TrieNode curr = root;
        for(int bit = maxBit; bit >= 0; bit--){
            int currentBit = (num >> bit) &1;

            if(curr.children[currentBit] == null){
                curr.children[currentBit] = new TrieNode();
            }

            curr = curr.children[currentBit];
        }
    }

    private int getBestXOR(int num, int maxBit, TrieNode root){
        TrieNode curr = root;
        int currentXOR = 0;

        for(int bit = maxBit; bit >= 0; bit--){
            int currentBit = (num >> bit) & 1;
            int toggledBit = currentBit ^ 1;

            if(curr.children[toggledBit] != null){
                currentXOR |= (1 << bit);
                curr = curr.children[toggledBit];
            }else{
                curr = curr.children[currentBit];
            }

        }

        return currentXOR;
    }
    public int findMaximumXOR(int[] nums) {
        int maxBit = getMaxBit(nums);

        TrieNode root = new TrieNode();

        for(int num : nums){
            insertNum(num, maxBit, root);
        }

        int ans = 0;

        for(int num : nums){
            ans = Math.max(ans, getBestXOR(num, maxBit, root));
        }

        return ans;
    }
}
