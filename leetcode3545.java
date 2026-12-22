import java.util.Arrays;

public class Main {

    public static int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;

        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }

    public static void main(String[] args) {

        System.out.println(minDeletion("abc", 2));
        System.out.println(minDeletion("aabb", 2));
        System.out.println(minDeletion("yyyzz", 1));
        System.out.println(minDeletion("aaabbc", 2));
    }
}

/*
 * LEETCODE 3545:
 * Minimum Deletions for At Most K Distinct Characters
 *
 * APPROACH:
 * Greedy + Frequency Counting + Sorting
 *
 * INTUITION:
 * To remove a distinct character, we must delete all
 * its occurrences.
 *
 * Therefore, removing a character costs its frequency.
 *
 * GREEDY CHOICE:
 * Remove characters having the smallest frequencies first.
 *
 * ALGORITHM:
 * 1. Count frequencies using int[26].
 * 2. Sort the frequency array.
 * 3. Remove the smallest 26-k frequencies.
 * 4. Return their sum.
 *
 * WHY GREEDY?
 * We need to eliminate the minimum number of character types.
 * Choosing the cheapest (least frequent) types minimizes
 * the total deletion cost.
 *
 * TIME: O(n)
 * SPACE: O(1)
 *
 * PATTERN:
 * When choosing which categories/items to eliminate
 * with a fixed removal count, sort their costs and
 * remove the cheapest ones.
 */
