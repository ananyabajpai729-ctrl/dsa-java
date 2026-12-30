# Implement Trie (Prefix Tree)

## Approach

I implemented a Trie using a separate `TrieNode` class.

A Trie is a tree-like data structure that is used to store strings. It is especially useful when we need to search for words or check whether a particular prefix exists.

Instead of storing complete words at each node, a Trie stores characters along different paths.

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

- `children`: An array of size 26 because we are dealing with lowercase English letters (a-z). Each index represents a character.
- `isEnd`: Tells whether a word ends at the current node.

Initially, all the children are `null` and `isEnd` is `false`.

## 2. Trie Class

```java
private TrieNode root;
```

The Trie has a root node which acts as the starting point.

```java
public Trie() {
    root = new TrieNode();
}
```

When a Trie object is created, we initialize the root node.

### Getting the index

```java
private int getIndex(char c) {
    return c - 'a';
}
```

Since we are using an array of size 26, we need to convert each character into an index.

For example:
- `'a' - 'a' = 0`
- `'b' - 'a' = 1`
- `'c' - 'a' = 2`

This way, every lowercase character gets an index between 0 and 25.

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
    }

    curr.isEnd = true;
}
```

For inserting a word:

1. Start from the root node.
2. Traverse each character of the word.
3. Find the index of the current character.
4. If a node for that character doesn't exist, create a new one.
5. Move to that child node.
6. After processing all characters, mark the last node's `isEnd` as `true`.

One thing to understand here is that if a prefix is already present in the Trie, we don't create those nodes again. We simply move through the existing nodes.

## 4. Search

```java
public boolean search(String word) {
    TrieNode curr = root;

    for(char ch : word.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            return false;
        }

        curr = curr.children[index];
    }

    return curr.isEnd;
}
```

Here, we check whether the complete word exists in the Trie.

- Start from the root.
- Traverse each character.
- If any character's node is missing, return `false`.
- Otherwise, keep moving forward.
- After reaching the last character, check `isEnd`.

**Why do we need `isEnd`?**

Suppose we inserted `"apple"`.

Now, if we search for `"app"`, all three characters will be present in the Trie because they are part of `"apple"`.

But `"app"` itself was never inserted as a complete word.

This is why simply checking whether we can reach the last character is not enough. We also need to check `isEnd`.

## 5. Starts With

```java
public boolean startsWith(String prefix) {
    TrieNode curr = root;

    for(char ch : prefix.toCharArray()) {
        int index = getIndex(ch);

        if(curr.children[index] == null) {
            return false;
        }

        curr = curr.children[index];
    }

    return true;
}
```

This is almost the same as the search operation.

The only difference is that here we don't need to check `isEnd`.

We just need to know whether we can traverse all the characters of the given prefix.

For example, if `"apple"` is inserted:
- `startsWith("app")` returns `true`.
- `search("app")` returns `false` unless `"app"` was also inserted separately.

## Complexity Analysis

Let `L` be the length of the word or prefix.

| Operation | Time Complexity |
|---|---|
| Insert | O(L) |
| Search | O(L) |
| StartsWith | O(L) |

**Space Complexity:**

Each TrieNode contains an array of 26 references and a boolean variable.

In the worst case, inserting a word of length L can create L new nodes.

For N inserted words, the maximum number of nodes is proportional to the total number of characters inserted.

## What I understood

The main thing I understood while implementing Trie is that we don't always need to store complete strings to search for them.

We can store characters one by one and use the path formed by those characters to represent a word.

Also, `search()` and `startsWith()` might look almost identical, but the role of `isEnd` makes the difference between checking a complete word and checking just a prefix.
