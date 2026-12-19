/*
 * 91. Decode Ways
 * Difficulty: Medium
 * Pattern: Dynamic Programming (1D)
 *
 * Problem:
 * A message containing letters from A-Z can be encoded into numbers using the
 * mapping:
 * 'A' -> "1"
 * 'B' -> "2"
 * ...
 * 'Z' -> "26"
 *
 * To decode an encoded message, all the digits must be grouped then mapped back
 * into letters using the reverse of the mapping above (there may be multiple
 * ways). For example, "11106" can be mapped into "AAJF" with the grouping
 * (1 1 10 6) or "KJF" with the grouping (11 10 6).
 *
 * Note that the grouping (1 11 06) is invalid because "06" cannot be mapped
 * into 'F' since "6" is different from "06".
 *
 * Given a string s containing only digits, return the number of ways to decode it.
 * The answer is guaranteed to fit in a 32-bit integer.
 *
 * Example 1:
 * Input: s = "12"
 * Output: 2
 * Explanation: "12" could be decoded as "AB" (1 2) or "L" (12).
 *
 * Example 2:
 * Input: s = "226"
 * Output: 3
 * Explanation: "226" could be decoded as "BZ" (2 26), "VF" (22 6), or "BBF" (2 2 6).
 *
 * Example 3:
 * Input: s = "06"
 * Output: 0
 *
 * Constraints:
 * - 1 <= s.length <= 100
 * - s contains only digits and may contain leading zeros
 *
 * Notes:
 * - dp[i] = number of ways to decode the prefix s[0..i).
 * - A single digit is valid if it is not '0'.
 * - A two-digit group is valid if it is between 10 and 26.
 * - Time: O(n). Space: O(1) with two rolling variables.
 */

public class DecodeWays {
    public int numDecodings(String s) {
    }
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //

    // int n = s.length();
    // int prev2 = 1;
    // int prev1 = s.charAt(0) == '0' ? 0 : 1;
    //
    // for (int i = 2; i <= n; i++) {
    //     int current = 0;
    //     if (s.charAt(i - 1) != '0') {
    //         current += prev1;
    //     }
    //     int two = Integer.parseInt(s.substring(i - 2, i));
    //     if (two >= 10 && two <= 26) {
    //         current += prev2;
    //     }
    //     prev2 = prev1;
    //     prev1 = current;
    // }
    //
    // return prev1;

    public static void main(String[] args) {
        DecodeWays sol = new DecodeWays();
        assert sol.numDecodings("12") == 2;
        assert sol.numDecodings("226") == 3;
        assert sol.numDecodings("06") == 0;
        System.out.println("All test cases passed!");
    }
}
