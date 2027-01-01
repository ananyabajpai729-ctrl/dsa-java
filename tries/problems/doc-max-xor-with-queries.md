# Maximum XOR With an Element From Array (Offline Queries + Binary Trie)

## Approach

In this problem, we are given an array `nums` and some queries. Each query contains two values, `x` and `m`.

For every query, we need to find the maximum XOR of `x` with an element from `nums` which is less than or equal to `m`.

If no such element exists, we return `-1`.

I used a Binary Trie along with the offline query approach to solve this problem.

The main observation is that instead of answering queries in the given order, we can sort them according to `m`.

We also sort the `nums` array.

This way, while processing queries, we can keep inserting eligible numbers into the Trie and reuse the Trie for the next queries.

## 1. TrieNode Class

```java
class TrieNode {
    TrieNode[] children;

    TrieNode() {
        children = new TrieNode[2];
    }
}
```

Each node has two children:

- Index 0 represents bit `0`.
- Index 1 represents bit `1`.

We are storing the binary representation of numbers, so we only need two children at every node.

## 2. Insert Number

```java
private void insert(int num, int maxBit, TrieNode root) {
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

This method inserts a number into the Binary Trie.

We start from bit 30 and move towards bit 0.

To extract a particular bit, I used:

```java
(num >> bit) & 1
```

If the corresponding child doesn't exist, we create a new node. Otherwise, we simply move to the existing node.

## 3. Get Maximum XOR

```java
private int getBestXOR(int num, int maxBit, TrieNode root) {
    TrieNode curr = root;
    int xor = 0;

    for(int bit = maxBit; bit >= 0; bit--) {
        int currentBit = (num >> bit) & 1;
        int toggledBit = currentBit ^ 1;

        if(curr.children[toggledBit] != null) {
            xor |= (1 << bit);
            curr = curr.children[toggledBit];
        } else {
            curr = curr.children[currentBit];
        }
    }

    return xor;
}
```

This method finds the maximum XOR that can be obtained using the given number and any number already inserted in the Trie.

For every bit, we try to find the opposite bit because:

- `0 ^ 1 = 1`
- `1 ^ 0 = 1`

Getting `1` at a higher bit position is more beneficial than getting `1` at a lower position.

So we start from the most significant bit.

If the opposite bit exists, we take that path and set the corresponding bit in the XOR result.

Otherwise, we take the same bit path.

Finally, we return the maximum XOR value.

## 4. Maximize XOR

```java
public int[] maximizeXor(int[] nums, int[][] queries) {
    Arrays.sort(nums);

    int maxBit = 30;
    TrieNode root = new TrieNode();

    int[] ans = new int[queries.length];
    int[][] tempQueries = new int[queries.length][3];

    for(int i = 0; i < queries.length; i++) {
        tempQueries[i][0] = queries[i][1];
        tempQueries[i][1] = queries[i][0];
        tempQueries[i][2] = i;
    }

    Arrays.sort(tempQueries, (a, b) -> Integer.compare(a[0], b[0]));

    int index = 0;

    for(int query[] : tempQueries) {
        int m = query[0];
        int x = query[1];
        int originalIndex = query[2];

        while(index < nums.length && nums[index] <= m) {
            insert(nums[index], maxBit, root);
            index++;
        }

        if(index == 0) {
            ans[originalIndex] = -1;
        } else {
            ans[originalIndex] = getBestXOR(x, maxBit, root);
        }
    }

    return ans;
}
```

This is where the offline query approach comes into the picture.

### Step 1: Sort the nums array

```java
Arrays.sort(nums);
```

We sort the numbers so that we can easily insert all numbers satisfying the condition `num <= m`.

### Step 2: Store queries in a temporary array

```java
for(int i = 0; i < queries.length; i++) {
    tempQueries[i][0] = queries[i][1];
    tempQueries[i][1] = queries[i][0];
    tempQueries[i][2] = i;
}
```

The original query format is:

`[x, m]`

But I store it as:

`[m, x, originalIndex]`

The reason for storing `m` first is that we want to sort the queries according to their limit.

I also store the original index because after sorting, the order of queries changes. We need to put the answers back in their original positions.

### Step 3: Sort queries

```java
Arrays.sort(tempQueries, (a, b) -> Integer.compare(a[0], b[0]));
```

Now the queries are sorted in increasing order of `m`.

This means we can process queries from the smallest limit to the largest limit.

### Step 4: Insert eligible numbers

```java
int index = 0;

for(int query[] : tempQueries) {
    int m = query[0];
    int x = query[1];
    int originalIndex = query[2];

    while(index < nums.length && nums[index] <= m) {
        insert(nums[index], maxBit, root);
        index++;
    }
}
```

Here, `index` keeps track of which numbers have already been inserted into the Trie.

For every query, we insert all numbers that satisfy:

`nums[index] <= m`

Since both the array and queries are sorted, we don't need to start from the beginning for every query.

We simply continue from where we stopped.

Also, we don't need to remove previously inserted numbers because the value of `m` is only increasing. So all previously inserted numbers are still valid for the current query.

### Step 5: Answer the query

```java
if(index == 0) {
    ans[originalIndex] = -1;
} else {
    ans[originalIndex] = getBestXOR(x, maxBit, root);
}
```

If `index == 0`, it means no number has been inserted into the Trie, so there is no eligible number for this query.

Otherwise, we find the maximum XOR using `getBestXOR()`.

We store the answer at `originalIndex` so that the final answer array follows the original query order.

## Complexity Analysis

Let:
- N = Length of the nums array.
- Q = Number of queries.
- B = Number of bits considered (31 in this implementation).

| Operation | Time Complexity |
|---|---|
| Sort nums | O(N log N) |
| Prepare and sort queries | O(Q log Q) |
| Insert all numbers | O(N × B) |
| Answer all queries | O(Q × B) |

**Overall Time Complexity:**

O(N log N + Q log Q + (N + Q) × B)

**Space Complexity:**

O(N + Q + N × B)

The Trie can contain at most O(N × B) nodes, while the temporary query array and answer array take O(Q) space.

## What I understood

The main thing I learned from this problem is how sorting can help us avoid rebuilding a data structure for every query.

If we tried to solve every query separately, we would have to consider all numbers satisfying the condition again and again.

Instead, by sorting both `nums` and the queries according to `m`, we can keep adding numbers to the same Trie.

The `index` variable is important here because it ensures that every number is inserted only once.

This combination of offline queries and Binary Trie makes the solution much more efficient.
