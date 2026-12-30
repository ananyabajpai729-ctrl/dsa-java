# Complete String (Trie)

## Approach

In this problem, we are given a list of strings and need to find the longest string such that all its prefixes are also present in the given list.

For example, if we have:

`["n", "ni", "nin", "ninj", "ninja", "ninga"]`

Then `"ninja"` is a valid answer because all its prefixes (`"n"`, `"ni"`, `"nin"`, `"ninj"`, `"ninja"`) are present.

I used a Trie to solve this problem.

The idea is to insert all the given words into the Trie and then check whether every prefix of a word exists as a complete word.

## 1. TrieNode Class

```java
class TrieNode {
    TrieNode[] children;
    boolean isEnd;

    TrieNode() {
        children = new TrieNode[26];
        isEnd = false;
    }
}
```

Each node contains:

- `children`: An array of size 26 to store the next characters.
- `isEnd`: Tells whether a complete word ends at the current node.

Since we are dealing with lowercase English letters, we can use an array of size 26.

## 2. Getting the Index

```java
private int getIndex(char c) {
    return c - 'a';
}
```

This converts a character into its corresponding index in the children array.

For example, `'a'` maps to 0, `'b'` maps to 1, and so on.

## 3. Insert

```java
private void insert(TrieNode root, String word) {
    TrieNode curr = root;

    for(char ch : word.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            curr.children[index] = new TrieNode();
        }

        curr = curr.children[index];
    }

    curr.isEnd = true;
}
```

First, I insert all the given words into the Trie.

For every character:
1. Calculate its index.
2. If the corresponding child doesn't exist, create a new node.
3. Move to that child.

After inserting all the characters, mark the last node as the end of a word.

This helps us distinguish between a complete word and just a prefix.

## 4. Check All Prefixes

```java
private boolean hasAllPrefixes(TrieNode root, String word) {
    TrieNode curr = root;

    for(char ch : word.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            return false;
        }

        curr = curr.children[index];

        if(!curr.isEnd) {
            return false;
        }
    }

    return true;
}
```

This is the main part of the solution.

Here, I traverse the Trie character by character.

After moving to each node, I check whether `isEnd` is true.

Why?

Because every prefix of the given word needs to be present as a complete word in the Trie.

For example, consider the word `"ninja"`.

While traversing, we check:

- `"n"` → Is it a complete word?
- `"ni"` → Is it a complete word?
- `"nin"` → Is it a complete word?
- `"ninj"` → Is it a complete word?
- `"ninja"` → Is it a complete word?

If even one of these checks fails, the word is not valid.

If all checks pass, we return `true`.

## 5. Complete String

```java
public String completeString(List<String> nums) {
    TrieNode root = new TrieNode();

    for(String word : nums) {
        insert(root, word);
    }

    String ans = "";

    for(String word : nums) {
        if(hasAllPrefixes(root, word)) {
            if((ans.length() < word.length()) ||
               (ans.length() == word.length() && ans.compareTo(word) > 0)) {
                ans = word;
            }
        }
    }

    return ans.isEmpty() ? "None" : ans;
}
```

First, I create the root node and insert all the words into the Trie.

Then I iterate over the original list and check which words have all their prefixes present using `hasAllPrefixes()`.

For every valid word, I update the answer based on two conditions:

1. If the current word is longer than the answer, update the answer.
2. If both words have the same length, choose the lexicographically smaller word.

For the second condition, I used:

```java
ans.compareTo(word) > 0
```

In Java, `compareTo()` returns a positive value when the first string is lexicographically greater than the second one.

So if the current answer is `"ninja"` and the new word is `"ninga"`, the smaller one will be selected.

Finally, if no valid word is found, return `"None"`.

## Complexity Analysis

Let:
- N = Number of words.
- L = Maximum length of a word.

| Operation | Time Complexity |
|---|---|
| Insert all words | O(N × L) |
| Check all prefixes | O(N × L) |
| Find the answer | O(N) comparisons, with string comparison taking up to O(L) |

**Overall Time Complexity:** O(N × L) for Trie operations, plus O(N × L) for answer selection in the worst case.

**Space Complexity:** O(N × L) in the worst case, since the Trie can contain up to O(N × L) nodes.

## What I understood

The interesting part of this problem was understanding how to use the `isEnd` variable.

Just checking whether a path exists in the Trie is not enough. We need to make sure that every prefix is actually a complete word.

That's why I check `isEnd` after moving to every node.

This problem also helped me understand how Trie can be used for problems involving prefixes, not just normal word searching.
