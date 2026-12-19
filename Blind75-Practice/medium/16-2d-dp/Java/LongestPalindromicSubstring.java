/*
 * 5. Longest Palindromic Substring
 * Difficulty: Medium
 * Pattern: Dynamic Programming / Expand Around Center
 *
 * Problem:
 * Given a string s, return the longest palindromic substring in s.
 *
 * Example 1:
 * Input: s = "babad"
 * Output: "bab"
 * Explanation: "aba" is also a valid answer.
 *
 * Example 2:
 * Input: s = "cbbd"
 * Output: "bb"
 *
 * Constraints:
 * - 1 <= s.length <= 1000
 * - s consists of only digits and English letters
 *
 * Notes:
 * - Every palindrome has a center. Expand outward while the ends match.
 * - Check both odd-length centers (one character) and even-length centers
 *   (between two characters).
 * - Track the best start index and length seen so far.
 * - Time: O(n^2). Space: O(1).
 */

public class LongestPalindromicSubstring {
    public String longestPalindrome(String s) {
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

    // int bestStart = 0;
    // int bestLen = 1;
    //
    // for (int i = 0; i < s.length(); i++) {
    //     int[] odd = expand(s, i, i);
    //     int[] even = expand(s, i, i + 1);
    //     if (odd[1] > bestLen) {
    //         bestStart = odd[0];
    //         bestLen = odd[1];
    //     }
    //     if (even[1] > bestLen) {
    //         bestStart = even[0];
    //         bestLen = even[1];
    //     }
    // }
    //
    // return s.substring(bestStart, bestStart + bestLen);
    //
    // private int[] expand(String s, int left, int right) {
    //     while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
    //         left--;
    //         right++;
    //     }
    //     int start = left + 1;
    //     int len = right - left - 1;
    //     return new int[] {start, len};
    // }

    public static void main(String[] args) {
        LongestPalindromicSubstring sol = new LongestPalindromicSubstring();
        String babad = sol.longestPalindrome("babad");
        assert babad.equals("bab") || babad.equals("aba");
        assert sol.longestPalindrome("cbbd").equals("bb");
        System.out.println("All test cases passed!");
    }
}
