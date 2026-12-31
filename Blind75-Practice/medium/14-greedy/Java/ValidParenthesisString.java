/*
 * 678. Valid Parenthesis String
 * Difficulty: Medium
 * Pattern: Greedy
 *
 * Problem:
 * Given a string s containing only three types of characters: '(', ')' and '*',
 * return true if s is valid.
 *
 * The '*' character can be treated as a single right parenthesis ')', a single
 * left parenthesis '(', or an empty string. A valid parenthesis string must have
 * every left parenthesis matched with a later right parenthesis and every right
 * parenthesis matched with an earlier left parenthesis.
 *
 * Example 1:
 * Input: s = "()"
 * Output: true
 *
 * Example 2:
 * Input: s = "(*)"
 * Output: true
 *
 * Example 3:
 * Input: s = "(*))"
 * Output: true
 *
 * Constraints:
 * - 1 <= s.length <= 100
 * - s[i] is '(', ')' or '*'
 */
public class ValidParenthesisString {
    public boolean checkValidString(String s) {
        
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

    // public boolean checkValidString(String s) {
    //     int openersStillNeedingClosers = 0;
    //     int closersWeCanAbsorb = 0;
    //     for (int i = 0; i < s.length(); i++) {
    //         char c = s.charAt(i);
    //         if (c == '(') {
    //             openersStillNeedingClosers++;
    //             closersWeCanAbsorb++;
    //         } else if (c == ')') {
    //             openersStillNeedingClosers--;
    //             closersWeCanAbsorb--;
    //         } else {
    //             openersStillNeedingClosers--;
    //             closersWeCanAbsorb++;
    //         }
    //         if (closersWeCanAbsorb < 0) {
    //             return false;
    //         }
    //         openersStillNeedingClosers = Math.max(openersStillNeedingClosers, 0);
    //     }
    //     return openersStillNeedingClosers == 0;
    // }
    

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement checkValidString and add checks.");
    }
}
