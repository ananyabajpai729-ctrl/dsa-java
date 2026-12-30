# Count Distinct Substrings (Trie)

## Approach

In this problem, we need to count the number of distinct substrings of a given string.

I used a Trie to solve this problem.

The main idea is to generate all possible substrings starting from each index and insert them into the Trie.

Whenever we encounter a character for which a TrieNode doesn't exist, we create a new node. This means we have found a new substring that wasn't present before, so we increase our answer.

We also count the empty substring, so initially `ans = 1`.

## 1. TrieNode Class

```java
class TrieNode {
    TrieNode[] children;

    TrieNode() {
        children = new TrieNode[26];
    }
}
```

Each node contains an array of size 26 because we are dealing with lowercase English letters.

Each index represents a character from `'a'` to `'z'`.

We don't need an `isEnd` variable here because we are counting distinct substrings based on the nodes created in the Trie.

## 2. Count Distinct Substrings

```java
public int countDistinctSubstring(String s) {
    TrieNode root = new TrieNode();

    int ans = 1; // for empty substring

    for(int start = 0; start < s.length(); start++) {
        TrieNode curr = root;

        for(int end = start; end < s.length(); end++) {
            int index = s.charAt(end) - 'a';

            if(curr.children[index] == null) {
                curr.children[index] = new TrieNode();
                ans++;
            }

            curr = curr.children[index];
        }
    }

    return ans;
}
```

Here, I am using two loops to generate all possible substrings.

- The outer loop decides the starting index.
- The inner loop extends the substring from that starting index to the end of the string.

For every starting index, I reset `curr` to the root because we need to start a new path in the Trie.

Now, for every character:

1. Calculate its index.
2. Check whether the corresponding child node exists.
3. If it doesn't exist, create a new node and increase `ans`.
4. Move to the child node.

The important observation here is that every new node represents a substring that we haven't encountered before.

If a node already exists, it means that the corresponding substring is already present in the Trie, so we don't increase the answer.

## Dry Run

Consider:

`s = "ab"`

Initially:

`ans = 1`

The 1 is for the empty substring.

Now we generate substrings:

- Starting at index 0:
  - `"a"` → New node created, ans = 2
  - `"ab"` → New node created, ans = 3

- Starting at index 1:
  - `"b"` → New node created, ans = 4

So the distinct substrings are:

`"", "a", "ab", "b"`

Final answer = **4**

## Complexity Analysis

Let N be the length of the string.

| Complexity | Value |
|---|---|
| Time | O(N²) |
| Space | O(N²) |

We generate all possible substrings using two nested loops.

In the worst case, the Trie can contain O(N²) nodes because there can be O(N²) distinct substrings.

## What I understood

The main observation in this problem is that we don't actually need to store all substrings separately in a HashSet.

A Trie can automatically share common prefixes between substrings.

For example, when we insert `"abc"` and `"abd"`, the path for `"ab"` is shared. Only the last character needs a separate node.

Also, every newly created node represents one new distinct substring. That's why we can count distinct substrings simply by counting the nodes created, along with 1 for the empty substring.
