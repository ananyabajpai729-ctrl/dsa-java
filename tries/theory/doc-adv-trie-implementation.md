# Implement Trie II (Prefix Tree)

## Approach

In this problem, I extended the basic Trie implementation to support a few more operations.

In the previous implementation, we were only checking whether a word or prefix existed. Here, we also need to keep track of how many times a word was inserted and how many words start with a particular prefix.

For this, I used two counters in every TrieNode:

- `endsHere`: Stores how many times a complete word ends at the current node.
- `includedIn`: Stores how many inserted words pass through the current node.

## 1. TrieNode Class

```java
class TrieNode {
    TrieNode[] children;
    int endsHere;
    int includedIn;

    TrieNode() {
        children = new TrieNode[26];
        endsHere = 0;
        includedIn = 0;
    }
}
```

Just like the basic Trie, every node has an array of 26 children.

The difference is that instead of using a boolean variable to mark the end of a word, I am using an integer.

This is because the same word can be inserted multiple times, so we need to maintain its frequency.

For example, if `"apple"` is inserted 3 times, its last node will have `endsHere = 3`.

Similarly, `includedIn` helps us count how many words contain the current node in their path.

## 2. Trie Initialization

```java
private TrieNode root;

public Trie() {
    root = new TrieNode();
}

private int getIndex(char c) {
    return c - 'a';
}
```

The root is the starting node of the Trie.

The `getIndex()` method converts a lowercase character into an array index between 0 and 25.

For example, `'a'` maps to index 0, `'b'` maps to index 1, and so on.

## 3. Insert

```java
public void insert(String word) {
    TrieNode curr = root;

    for(char ch : word.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            curr.children[index] = new TrieNode();
        }

        curr = curr.children[index];
        curr.includedIn += 1;
    }

    curr.endsHere += 1;
}
```

While inserting a word:

1. Start from the root.
2. Traverse each character of the word.
3. Create a new node if it doesn't already exist.
4. Move to the child node.
5. Increase `includedIn` because one more word is passing through this node.
6. After processing the complete word, increase `endsHere`.

One important thing here is that both counters are incremented separately.

`includedIn` is updated for every character, whereas `endsHere` is updated only at the last node.

Also, if the same word is inserted again, we don't create new nodes. We just increase the counters.

## 4. Count Words Equal To

```java
public int countWordsEqualTo(String word) {
    TrieNode curr = root;

    for(char ch : word.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            return 0;
        }

        curr = curr.children[index];
    }

    return curr.endsHere;
}
```

This method returns how many times the exact word has been inserted.

We traverse the Trie character by character.

If any node is missing, the word doesn't exist, so we return 0.

Otherwise, after reaching the last character, we return `endsHere`.

We need `endsHere` here because a word can also be a prefix of another word.

For example, if `"apple"` and `"app"` are inserted, reaching the node for `"app"` doesn't tell us how many times `"app"` itself was inserted. That's what `endsHere` keeps track of.

## 5. Count Words Starting With

```java
public int countWordsStartingWith(String prefix) {
    TrieNode curr = root;

    for(char ch : prefix.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            return 0;
        }

        curr = curr.children[index];
    }

    return curr.includedIn;
}
```

This method counts how many inserted words start with the given prefix.

We traverse the Trie until we reach the last character of the prefix.

If the path doesn't exist, return 0.

Otherwise, return `includedIn` of that node.

We don't check `endsHere` here because we want all words passing through that node, including the word represented by the prefix itself.

## 6. Erase

```java
public void erase(String word) {
    if(countWordsEqualTo(word) == 0) {
        return;
    }

    TrieNode curr = root;

    for(char ch : word.toCharArray()) {
        int index = getIndex(ch);

        curr = curr.children[index];
        curr.includedIn -= 1;
    }

    curr.endsHere -= 1;
}
```

Before deleting, I first check whether the word actually exists using `countWordsEqualTo()`.

This is important because we should not decrease the counters if the word was never inserted.

If the word exists:

1. Start from the root.
2. Traverse the characters of the word.
3. Decrease `includedIn` at every node in the path.
4. After reaching the last node, decrease `endsHere`.

We are only decreasing the counters here. We don't actually delete the TrieNodes.

This works because even if a word is erased, some of its characters and prefixes might still be needed by other words.

For example, if `"apple"` and `"app"` are inserted and we erase `"apple"`, the nodes for `"app"` are still needed.

## Complexity Analysis

Let `L` be the length of the given word or prefix.

| Operation | Time Complexity |
|---|---|
| Insert | O(L) |
| CountWordsEqualTo | O(L) |
| CountWordsStartingWith | O(L) |
| Erase | O(L) |

**Space Complexity:**

Each node stores an array of 26 references and two integer counters.

In the worst case, inserting a word of length L can create L new nodes.

The total space depends on the number of distinct prefixes stored in the Trie.

## What I understood

The main difference between this problem and the basic Trie is the use of counters instead of just a boolean variable.

I understood that:

- `endsHere` helps in counting exact occurrences of a word.
- `includedIn` helps in counting words having a particular prefix.
- While erasing, we only need to decrease the counters. We don't necessarily have to remove the nodes.

This also helped me understand how a Trie can handle duplicate words, which wasn't possible with just a boolean `isEnd` variable.
