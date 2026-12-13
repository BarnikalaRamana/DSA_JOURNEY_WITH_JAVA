LeetCode 14 – Longest Common Prefix

Problem

Find the longest common prefix among an array of strings.

If no common prefix exists, return an empty string.

Approach: Character-by-Character Comparison

1. Initialize an empty string "res" to store the common prefix.
2. Check whether the input array is empty.
3. Take the first string ("strs[0]") as the reference string.
4. Traverse each character of the first string using the outer loop.
5. Compare that character with the corresponding character of all remaining strings using the inner loop.
6. If a character doesn't match or a string ends, return "res".
7. If all characters match, append the character to "res".
8. Return "res" after completing the loops.

Example

Input:

["flower", "flow", "flight"]

Output:

"fl"

Explanation:

- Compare "f" → Matches.
- Compare "l" → Matches.
- Compare "o" → Does not match.
- Return ""fl"".

Complexity Analysis

- Time Complexity: O(n × m)
- Space Complexity: O(m)

Where:

- n = Number of strings.
- m = Length of the first string.

Language

Java

LeetCode

Problem Number: 14
Difficulty: Easy