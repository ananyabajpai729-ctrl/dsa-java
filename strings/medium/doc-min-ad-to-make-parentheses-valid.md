# Minimum Add to Make Parentheses Valid

## Approach

In this problem, we are given a string containing only `'('` and `')'`.

We need to find the minimum number of parentheses we need to add to make the string valid.

I solved this using two variables instead of using a stack.

- `open`: Keeps track of unmatched opening brackets.
- `addsReq`: Keeps track of how many opening brackets we need to add because we encountered a closing bracket without a matching opening bracket.

## Code Explanation

```java
public int minAddToMakeValid(String s) {
    int open = 0;
    int addsReq = 0;

    for(int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if(c == '(') {
            open++;
        }

        if(c == ')') {
            if(open > 0) {
                open--;
            } else {
                addsReq++;
            }
        }
    }

    return addsReq + open;
}
```

We traverse the string character by character.

**Case 1: When we encounter `'('`**

```java
if(c == '(') {
    open++;
}
```

We increase `open` because we have found an opening bracket which needs a matching closing bracket.

**Case 2: When we encounter `')'`**

```java
if(c == ')') {
    if(open > 0) {
        open--;
    } else {
        addsReq++;
    }
}
```

There are two possibilities:

- If `open > 0`, it means we already have an unmatched opening bracket. So we can use it to match the current closing bracket and decrease `open`.
- If `open == 0`, there is no opening bracket available to match the current closing bracket. So we need to add an opening bracket before it, and increase `addsReq`.

Finally:

```java
return addsReq + open;
```

We add both variables because:

- `addsReq` counts the opening brackets we need to add.
- `open` counts the remaining unmatched opening brackets, for which we need to add closing brackets.

## Dry Run

Consider:

`s = "()))(("`

Initially:

`open = 0, addsReq = 0`

| Character | open | addsReq |
|---|---:|---:|
| `(` | 1 | 0 |
| `)` | 0 | 0 |
| `)` | 0 | 1 |
| `)` | 0 | 2 |
| `(` | 1 | 2 |
| `(` | 2 | 2 |

At the end:

- We need 2 opening brackets for the unmatched closing brackets.
- We need 2 closing brackets for the unmatched opening brackets.

Answer = `2 + 2 = 4`

## Complexity Analysis

**Time Complexity:** O(N)

We traverse the string only once, where N is the length of the string.

**Space Complexity:** O(1)

We are only using two variables, irrespective of the input size.

## What I understood

The main thing I understood here is that we don't always need a stack to solve parenthesis problems.

Since we only need the minimum number of additions and not the actual arrangement of brackets, two counters are enough.

We just need to keep track of unmatched opening and closing brackets separately and add them at the end.
