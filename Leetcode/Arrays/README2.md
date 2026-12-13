Reverse Integer – LeetCode 7
Problem Details
Problem Number: 7
Problem Name: Reverse Integer
Difficulty: Medium
Problem Type: Mathematics, Integer Manipulation
Programming Language: Java
Platform: LeetCode
Problem Description

Given a signed 32-bit integer x, reverse its digits and return the reversed integer.

If reversing the integer causes the value to go outside the signed 32-bit integer range, return 0.

Integer Range:

Minimum: -2147483648
Maximum: 2147483647
Approach: Mathematical Reversal

The integer is reversed digit by digit using the modulo (%) and division (/) operators.

Algorithm
Initialize result = 0.
Extract the last digit using x % 10.
Remove the last digit using x / 10.
Check for integer overflow before updating the result.
Append the extracted digit to the reversed number.
Repeat until x becomes 0.
Return the reversed integer.

Examples
Input	   Output
123	        321
-123	   -321
120	         21
1534236469	  0
Overflow Handling

Java's int data type supports values between -2147483648 and 2147483647.

Before performing the operation:

java
result = result * 10 + digit;


We check whether the operation causes integer overflow.

Positive overflow: Check against Integer.MAX_VALUE / 10 and the last digit 7.
Negative overflow: Check against Integer.MIN_VALUE / 10 and the last digit -8.

These conditions prevent overflow before performing the calculation.

Complexity Analysis
Time Complexity: O(log₁₀ |x|) – Each digit is processed exactly once.
Space Complexity: O(1) – Only a constant amount of extra space is used.
Concepts Learned
Integer manipulation
Modulo (%) operator
Integer division (/) operator
While loops
Conditional statements
Integer overflow handling
Boundary value checking
LeetCode Link

Reverse Integer – LeetCode Problem 7

Status: Solved

Language: Java

Difficulty: Medium