/*
 * 139. Word Break
 * Difficulty: Medium
 * Pattern: Dynamic Programming (1D)
 *
 * Problem:
 * Given a string s and a dictionary of strings wordDict, return true if s can
 * be segmented into a space-separated sequence of one or more dictionary words.
 *
 * Note that the same word in the dictionary may be reused multiple times in
 * the segmentation.
 *
 * Example 1:
 * Input: s = "leetcode", wordDict = ["leet","code"]
 * Output: true
 * Explanation: "leet code"
 *
 * Example 2:
 * Input: s = "applepenapple", wordDict = ["apple","pen"]
 * Output: true
 * Explanation: "apple pen apple"
 *
 * Example 3:
 * Input: s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
 * Output: false
 *
 * Constraints:
 * - 1 <= s.length <= 300
 * - 1 <= wordDict.length <= 1000
 * - 1 <= wordDict[i].length <= 20
 * - s and wordDict[i] consist of only lowercase English letters
 * - All the strings of wordDict are unique
 *
 * Notes:
 * - dp[i] = true if the prefix s[0..i) can be segmented.
 * - dp[0] = true for the empty prefix.
 * - For each end index, try every start index j < i. If dp[j] is true and
 *   s[j..i) is a dictionary word, then dp[i] is true.
 * - Time: O(n^2 * L) with a hash set lookup, where L is word length.
 *   Space: O(n + dict).
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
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

    // Set<String> words = new HashSet<>(wordDict);
    // boolean[] dp = new boolean[s.length() + 1];
    // dp[0] = true;
    //
    // for (int end = 1; end <= s.length(); end++) {
    //     for (int start = 0; start < end; start++) {
    //         if (dp[start] && words.contains(s.substring(start, end))) {
    //             dp[end] = true;
    //             break;
    //         }
    //     }
    // }
    //
    // return dp[s.length()];

    public static void main(String[] args) {
        WordBreak sol = new WordBreak();
        assert sol.wordBreak("leetcode", Arrays.asList("leet", "code"));
        assert sol.wordBreak("applepenapple", Arrays.asList("apple", "pen"));
        assert !sol.wordBreak("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat"));
        System.out.println("All test cases passed!");
    }
}
