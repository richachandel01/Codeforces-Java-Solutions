# Codeforces 381A - Sereja and Dima

## Problem
Sereja and Dima play a game with n cards arranged in a row. Each player can pick either the leftmost or rightmost card during their turn.

Both players choose the card with the larger value. Sereja plays first.

Calculate the final scores of Sereja and Dima.

## Approach
1. Read the number of cards and store their values in an array.
2. Initialize two pointers:
   - `left = 0`
   - `right = n - 1`
3. Use a boolean variable to track whose turn it is.
4. Compare the leftmost and rightmost cards.
5. Pick the larger card and move the corresponding pointer.
6. Add the picked card to the current player's score.
7. Alternate turns until all cards are picked.
8. Print both scores.

## Java Concepts Used
- Arrays
- Two Pointers
- Greedy Approach
- While Loop
- Conditional Statements

## Complexity Analysis
- **Time Complexity:** O(n), because every card is picked exactly once.
- **Space Complexity:** O(n), for storing the card values.

## Language
Java