# Maximum XOR of Two Numbers in an Array (Trie)

## Approach

In this problem, we need to find the maximum XOR value that can be obtained by taking any two numbers from the given array.

I used a Binary Trie to solve this problem.

Unlike the previous Trie problems where we stored characters, here we store the binary representation of numbers.

Since every bit can either be `0` or `1`, each TrieNode has only two children.

The main idea is to insert the binary representation of all numbers into the Trie and then, for every number, try to find another number that gives the maximum possible XOR.

## 1. TrieNode Class

```java
class TrieNode {
    TrieNode[] children;

    TrieNode() {
        children = new TrieNode[2];
    }
}
```

Here, each node has only two children:

- Index 0 represents bit `0`.
- Index 1 represents bit `1`.

We don't need an `isEnd` variable because we are not searching for complete words or numbers. We are just storing their binary paths.

## 2. Finding the Maximum Bit

```java
private int getMaxBit(int[] nums) {
    int maxNum = nums[0];

    for(int num : nums) {
        if(num > maxNum) {
            maxNum = num;
        }
    }

    if(maxNum == 0) return 0;

    return (int)(Math.log(maxNum) / Math.log(2));
}
```

Before inserting numbers into the Trie, I find the maximum number in the array.

This helps us determine how many bits we need to consider.

For example, if the maximum number is 10:

Binary representation = `1010`

Its highest set bit is at index 3.

So we only need to traverse from bit 3 to bit 0.

I used logarithm to calculate the highest set bit.

## 3. Insert Number

```java
private void insertNum(int num, int maxBit, TrieNode root) {
    TrieNode curr = root;

    for(int bit = maxBit; bit >= 0; bit--) {
        int currentBit = (num >> bit) & 1;

        if(curr.children[currentBit] == null) {
            curr.children[currentBit] = new TrieNode();
        }

        curr = curr.children[currentBit];
    }
}
```

Here, I insert the binary representation of a number into the Trie.

We start from the most significant bit and move towards the least significant bit.

To extract each bit, I used:

```java
(num >> bit) & 1
```

The right shift moves the required bit to the last position, and `& 1` extracts that bit.

For every bit:
1. Check whether the corresponding child exists.
2. If it doesn't exist, create a new node.
3. Move to that child.

This way, the binary representation of every number gets stored in the Trie.

## 4. Get Maximum XOR

```java
private int getBestXOR(int num, int maxBit, TrieNode root) {
    TrieNode curr = root;
    int currentXOR = 0;

    for(int bit = maxBit; bit >= 0; bit--) {
        int currentBit = (num >> bit) & 1;
        int toggledBit = currentBit ^ 1;

        if(curr.children[toggledBit] != null) {
            currentXOR |= (1 << bit);
            curr = curr.children[toggledBit];
        } else {
            curr = curr.children[currentBit];
        }
    }

    return currentXOR;
}
```

This is the main part of the solution.

While calculating XOR, we know that:

- `0 ^ 0 = 0`
- `1 ^ 1 = 0`
- `0 ^ 1 = 1`
- `1 ^ 0 = 1`

So, to get the maximum XOR, we should try to get a different bit at every position.

For every bit:

1. Extract the current bit of the number.
2. Find its opposite using `currentBit ^ 1`.
3. Check whether that opposite bit exists in the Trie.
4. If it exists, choose it because it will give us `1` at that position in XOR.
5. Set that bit in `currentXOR` using `1 << bit`.
6. Otherwise, move to the same bit because that's the only available option.

The reason we start from the most significant bit is that higher bits contribute more to the final XOR value.

For example, setting bit 3 gives us 8, whereas setting bit 0 gives us only 1.

So we always try to maximize the higher bits first.

## 5. Find Maximum XOR

```java
public int findMaximumXOR(int[] nums) {
    int maxBit = getMaxBit(nums);

    TrieNode root = new TrieNode();

    for(int num : nums) {
        insertNum(num, maxBit, root);
    }

    int ans = 0;

    for(int num : nums) {
        ans = Math.max(ans, getBestXOR(num, maxBit, root));
    }

    return ans;
}
```

First, I calculate the maximum bit position and create the root node.

Then I insert all the numbers into the Trie.

After that, I iterate over the array again.

For every number, I call `getBestXOR()` to find the maximum XOR it can produce with another number present in the Trie.

Finally, I take the maximum of all these values.

## Complexity Analysis

Let:
- N = Number of elements in the array.
- B = Number of bits considered.

| Operation | Time Complexity |
|---|---|
| Find maximum bit | O(N) |
| Insert all numbers | O(N × B) |
| Find best XOR for all numbers | O(N × B) |

**Overall Time Complexity:** O(N × B)

**Space Complexity:** O(N × B) in the worst case because each number can create up to B new TrieNodes.

Here, B is the number of bits required to represent the maximum number.

## What I understood

The main thing I learned from this problem is that Trie is not limited to storing strings.

We can also use it for numbers by storing their binary representations.

The interesting part was understanding the greedy approach used while finding the maximum XOR.

Instead of trying every possible pair of numbers, we use the Trie to greedily choose the opposite bit whenever possible.

Also, starting from the most significant bit is important because we want to maximize the overall XOR value, not just the number of set bits.
