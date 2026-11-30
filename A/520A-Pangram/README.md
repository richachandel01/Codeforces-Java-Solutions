# Codeforces 520A - Pangram

## Problem
A string is called a pangram if it contains all 26 letters of the English alphabet at least once.

Given a string containing uppercase and lowercase Latin letters, determine whether it is a pangram.

Print `YES` if all 26 letters are present; otherwise, print `NO`.

## Example

**Input:**
```text
35
TheQuickBrownFoxJumpsOverTheLazyDog
```

**Output:**
```text
YES
```

## Approach
1. Read the length `n` and the input string.
2. Convert the string to lowercase using `toLowerCase()`.
3. Create a boolean array of size 26 to track the letters.
4. Traverse the string and mark each letter as present using `alphabet[ch - 'a'] = true`.
5. Check whether all 26 positions are true.
6. Print `YES` if every letter is present; otherwise, print `NO`.

## Java Concepts Used
- Strings
- Character manipulation
- Boolean arrays
- Loops
- Conditional statements

## Complexity Analysis
- **Time Complexity:** O(n), where n is the length of the string.
- **Space Complexity:** O(1), because the boolean array always contains exactly 26 elements.

## Key Learning
A boolean array of size 26 is an efficient way to track the presence of lowercase English alphabet characters.

## Language
Java