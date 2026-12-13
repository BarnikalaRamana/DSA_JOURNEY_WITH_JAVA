LeetCode #1 – Two Sum

Problem Details

- Platform: LeetCode
- Problem Number: 1
- Topic: Array
- Difficulty: Easy
- Language: Java
- Approach: Brute Force

Problem Description

Given an array of integers "nums" and an integer "target", return the indices of the two numbers whose sum equals the target.

Each input has exactly one solution, and the same element cannot be used twice.

Example

Input:

nums = [2, 7, 11, 15]
target = 9

Output:

[0, 1]

Explanation:

nums[0] + nums[1] = 2 + 7 = 9.

Therefore, the indices are [0, 1].

Approach – Brute Force

1. Use two nested loops to traverse the array.
2. The outer loop selects the first element.
3. The inner loop selects the next element.
4. Check whether their sum equals the target.
5. If the sum matches, return their indices.
6. If no pair is found, return an empty array.

Complexity Analysis

- Time Complexity: O(n²) – Two nested loops are used to check pairs of elements.
- Space Complexity: O(1) – No extra data structures are used.

What I Learned

- Array traversal using nested loops.
- Using conditional statements.
- Returning array indices.
- Understanding the Brute Force approach.