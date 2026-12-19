/*
 * 647. Palindromic Substrings
 * Difficulty: Medium
 * Pattern: Dynamic Programming / Expand Around Center
 *
 * Problem:
 * Given a string s, return the number of palindromic substrings in it.
 *
 * A string is a palindrome when it reads the same backward as forward.
 * A substring is a contiguous sequence of characters within the string.
 *
 * Example 1:
 * Input: s = "abc"
 * Output: 3
 * Explanation: Three palindromic strings: "a", "b", "c".
 *
 * Example 2:
 * Input: s = "aaa"
 * Output: 6
 * Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
 *
 * Constraints:
 * - 1 <= s.length <= 1000
 * - s consists of lowercase English letters
 *
 * Notes:
 * - Every palindrome has a center. Expand outward while the ends match.
 * - There are 2n - 1 centers: n single-character centers and n - 1 gaps.
 * - Time: O(n^2). Space: O(1).
 */

public class PalindromicSubstrings {
    public int countSubstrings(String s) {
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

    // int count = 0;
    // for (int i = 0; i < s.length(); i++) {
    //     count += expand(s, i, i);
    //     count += expand(s, i, i + 1);
    // }
    // return count;
    //
    // private int expand(String s, int left, int right) {
    //     int count = 0;
    //     while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
    //         count++;
    //         left--;
    //         right++;
    //     }
    //     return count;
    // }

    public static void main(String[] args) {
        PalindromicSubstrings sol = new PalindromicSubstrings();
        assert sol.countSubstrings("abc") == 3;
        assert sol.countSubstrings("aaa") == 6;
        System.out.println("All test cases passed!");
    }
}
