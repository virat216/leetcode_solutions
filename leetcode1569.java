
import java.util.*;

public class Main {
    private static final long MOD = 1_000_000_007L;
    private static long[][] comb;

    public static int numOfWays(int[] nums) {
        int n = nums.length;

        comb = new long[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            comb[i][0] = comb[i][i] = 1;

            for (int j = 1; j < i; j++) {
                comb[i][j] =
                    (comb[i - 1][j - 1]
                    + comb[i - 1][j]) % MOD;
            }
        }

        List<Integer> values = new ArrayList<>();
        for (int num : nums) {
            values.add(num);
        }

        return (int) ((solve(values) - 1 + MOD) % MOD);
    }

    private static long solve(List<Integer> nums) {
        int n = nums.size();

        if (n <= 2) {
            return 1;
        }

        int root = nums.get(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for (int i = 1; i < n; i++) {
            int value = nums.get(i);

            if (value < root) {
                left.add(value);
            } else {
                right.add(value);
            }
        }

        long leftWays = solve(left);
        long rightWays = solve(right);

        long interleavings = comb[n - 1][left.size()];

        return (((interleavings * leftWays) % MOD)
                * rightWays) % MOD;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 3};
        System.out.println(numOfWays(nums));
    }
}

/*
LeetCode 1569: Number of Ways to Reorder Array to Get Same BST

BRUTE FORCE:
Generate every permutation, build its BST, and compare it
with the original BST. This is factorial time.

OPTIMAL APPROACH:
Recursion + Combinatorics.

1. The first element is the root.
2. Partition remaining values into left and right subtrees.
3. Recursively count valid reorderings of each subtree.
4. Interleave left and right sequences while preserving
   their internal relative orders.
5. Multiply the subtree counts by C(n - 1, leftSize).
6. Subtract 1 to exclude the original ordering.

FORMULA:
ways(nums) =
    C(n - 1, leftSize)
    * ways(left)
    * ways(right)

WHY IT WORKS:
The relative order of elements within each subtree must
remain unchanged to preserve that subtree's BST.
Only the positions occupied by left and right elements
can be interleaved.

DRY RUN:
nums = [2, 1, 3]
left = [1], right = [3]
C(2, 1) = 2
Total ways = 2 * 1 * 1 = 2
Exclude original ordering: 2 - 1 = 1

TIME COMPLEXITY: O(n^2)
SPACE COMPLEXITY: O(n^2)

PATTERN:
BST recursion + Pascal's triangle + Combinatorics.
*/


