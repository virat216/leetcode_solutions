import java.util.Arrays;

public class Main {

    public static long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long current = 0;
        long answer = 0;

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            current += i - last[ch];

            last[ch] = i;

            answer += current;
        }

        return answer;
    }

    public static void main(String[] args) {

        System.out.println(appealSum("abbca"));
        System.out.println(appealSum("code"));
        System.out.println(appealSum("aba"));
    }
}

/*
 * LEETCODE 2262: Total Appeal of A String
 *
 * APPROACH:
 * Contribution Technique + Dynamic Programming
 *
 * APPEAL:
 * Number of distinct characters in a string.
 *
 * VARIABLES:
 * last[26] = previous occurrence of each character.
 * current  = total appeal of substrings ending at index i.
 * answer   = total appeal of all substrings.
 *
 * INITIALIZATION:
 * Arrays.fill(last, -1);
 *
 * KEY FORMULA:
 * current += i - last[ch];
 * answer += current;
 * last[ch] = i;
 *
 * INTUITION:
 * When a character appears at index i, it contributes
 * a new distinct character to all substrings starting
 * after its previous occurrence.
 *
 * Number of such substrings = i - previousIndex.
 *
 * WHY DP?
 * Instead of recalculating the appeal of every substring,
 * reuse the total appeal of substrings ending at i-1.
 *
 * DRY RUN:
 * s = "aba"
 *
 * i = 0: current = 1, answer = 1
 * i = 1: current = 3, answer = 4
 * i = 2: current = 4, answer = 8
 *
 * FINAL ANSWER = 8
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 *
 * PATTERN:
 * Contribution Technique.
 * Count how much each element contributes to all
 * possible subarrays/substrings instead of generating them.
 */
