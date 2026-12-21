public class Main {

    private static Boolean[][][] memo;

    public static boolean possiblyEquals(String s1, String s2) {
        memo = new Boolean[s1.length() + 1]
                           [s2.length() + 1][2001];

        return dfs(s1, s2, 0, 0, 0);
    }

    private static boolean dfs(
            String s1, String s2,
            int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int index = diff + 1000;

        if (memo[i][j][index] != null) {
            return memo[i][j][index];
        }

        boolean result = false;

        if (i < s1.length() &&
                Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                    k < i + 3 &&
                    Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }

        } else if (j < s2.length() &&
                Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                    k < j + 3 &&
                    Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }

        } else if (diff > 0) {

            if (j < s2.length()) {
                result = dfs(s1, s2, i, j + 1, diff - 1);
            }

        } else if (diff < 0) {

            if (i < s1.length()) {
                result = dfs(s1, s2, i + 1, j, diff + 1);
            }

        } else {

            if (i < s1.length() && j < s2.length() &&
                    s1.charAt(i) == s2.charAt(j)) {

                result = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        memo[i][j][index] = result;
        return result;
    }

    public static void main(String[] args) {

        System.out.println(
                possiblyEquals("internationalization", "i18n")
        );

        System.out.println(
                possiblyEquals("l123e", "44")
        );

        System.out.println(
                possiblyEquals("a5b", "c5b")
        );
    }
}

/*
 * LEETCODE 2060: Check if an Original String Exists Given Two Encoded Strings
 *
 * APPROACH:
 * DFS + Dynamic Programming + Memoization
 *
 * STATE:
 * dfs(i, j, diff)
 *
 * i    = current index in s1
 * j    = current index in s2
 * diff = unmatched character count
 *
 * diff > 0: s1 has extra characters.
 * diff < 0: s2 has extra characters.
 * diff = 0: both strings are aligned.
 *
 * TRANSITIONS:
 *
 * 1. If s1[i] is a digit:
 *    Parse every possible number using up to 3 digits.
 *    Add the parsed number to diff.
 *
 * 2. If s2[j] is a digit:
 *    Parse every possible number using up to 3 digits.
 *    Subtract the parsed number from diff.
 *
 * 3. If diff > 0:
 *    Consume one character from s2.
 *    diff--;
 *
 * 4. If diff < 0:
 *    Consume one character from s1.
 *    diff++;
 *
 * 5. If diff == 0:
 *    Both current characters must be equal.
 *    Advance both pointers.
 *
 * BASE CASE:
 * Both strings must be completely processed AND diff == 0.
 *
 * WHY MEMOIZATION?
 * The same (i, j, diff) state can be reached through
 * different interpretations of digit sequences.
 * Store previously calculated results to avoid recomputation.
 *
 * TIME COMPLEXITY: O(m * n * D * 3)
 * SPACE COMPLEXITY: O(m * n * D)
 *
 * IMPORTANT PATTERN:
 * When comparing encoded strings with numeric wildcards,
 * track the difference in unmatched character counts
 * instead of generating the original strings.
 */
