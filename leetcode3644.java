
import java.util.Arrays;

public class Main {
    public static int sortPermutation(int[] nums) {
        int ans = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i) {
                ans &= nums[i];
            }
        }

        return Math.max(ans, 0);
    }

    public static void main(String[] args) {
        int[] nums = {0, 3, 2, 1};

        System.out.println(sortPermutation(nums));
    }
}

/*
LeetCode 3644: Maximum K to Sort a Permutation

BRUTE FORCE:
Try candidate values of k and check whether the permutation
can be sorted using only allowed swaps.
This is inefficient.

OPTIMAL APPROACH:
Bit Manipulation + Bitwise AND.

1. Initialize ans = -1 (all bits set).
2. Traverse every index i.
3. If nums[i] != i, update ans &= nums[i].
4. Return Math.max(ans, 0).

WHY IT WORKS:
Only misplaced elements need to move. The maximum feasible
k is the bitwise AND of all misplaced values, retaining
only bits shared by every value that must be rearranged.
If the array is already sorted, return 0.

DRY RUN:
nums = [0, 3, 2, 1]
Misplaced values: 3 and 1
3 & 1 = 1
Answer = 1

TIME COMPLEXITY: O(n)
SPACE COMPLEXITY: O(1)

PATTERN:
Bit Manipulation + Bitwise AND.
*/

