
import java.util.*;

public class Main {
    public static List<Integer> targetIndices(int[] nums, int target) {
        int smaller = 0;
        int equal = 0;

        for (int num : nums) {
            if (num < target) {
                smaller++;
            } else if (num == target) {
                equal++;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = smaller; i < smaller + equal; i++) {
            result.add(i);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 2, 3};
        int target = 2;

        System.out.println(targetIndices(nums, target));
    }
}

/*
LeetCode 2089: Find Target Indices After Sorting Array

BRUTE FORCE:
Sort the array, then traverse it and collect every index
whose value equals target.

Time: O(n log n)

OPTIMAL APPROACH:
Counting.

1. Count elements smaller than target.
2. Count elements equal to target.
3. Target indices start at smaller.
4. Return equal consecutive indices.

WHY IT WORKS:
After sorting, all elements smaller than target appear
before it, and all equal elements occupy consecutive
positions. Therefore, the smaller count gives the first
target index.

DRY RUN:
nums = [1, 2, 5, 2, 3], target = 2
smaller = 1
equal = 2
Answer = [1, 2]

TIME COMPLEXITY: O(n)
AUXILIARY SPACE: O(1), excluding output.
OUTPUT SPACE: O(k)

PATTERN:
Counting + Sorted-Index Reasoning.
*/
