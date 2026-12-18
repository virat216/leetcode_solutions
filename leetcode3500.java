
import java.util.*;

public class Main {

    public static long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {

                long subCost =
                        prefixCost[j + 1] - prefixCost[i];

                long prefixNumSum = prefixNums[j + 1];

                long currentCost =
                        prefixNumSum * subCost
                        + (long) k * (prefixCost[n] - prefixCost[i])
                        + dp[j + 1];

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }

    public static void main(String[] args) {

        int[] nums = {3, 1, 4};
        int[] cost = {4, 6, 6};
        int k = 1;

        System.out.println(minimumCost(nums, cost, k));
    }
}


/*
LEETCODE 3500: MINIMUM COST TO DIVIDE ARRAY
INTO SUBARRAYS

DIFFICULTY: HARD

PATTERN:
Dynamic Programming + Prefix Sum

PROBLEM:
Divide nums into contiguous subarrays.
Minimize the sum of their costs.

COST OF SUBARRAY [l...r]:
(prefix sum of nums through r + k * order)
* (sum of cost[l...r])

BRUTE FORCE:
- Generate every possible partition.
- Calculate total cost for each partition.
- Time: O(2^n * n) approximately.

OPTIMAL APPROACH:

PREFIX SUMS:
prefixNums[i] = sum of nums[0...i-1]
prefixCost[i] = sum of cost[0...i-1]

DP STATE:
dp[i] = minimum cost to divide nums[i...n-1].

BASE CASE:
dp[n] = 0

TRANSITION:

For every j from i to n-1:

subCost = prefixCost[j+1] - prefixCost[i]

prefixNumSum = prefixNums[j+1]

currentCost =
    prefixNumSum * subCost
    + k * (prefixCost[n] - prefixCost[i])
    + dp[j+1]

dp[i] = min(dp[i], currentCost)

ANSWER:
dp[0]

DRY RUN:
nums = [3,1,4]
cost = [4,6,6]
k = 1

Optimal partition:
[3,1] | [4]

First subarray cost = 50
Second subarray cost = 60

Minimum total cost = 110

COMPLEXITY:
Time: O(n^2)
Space: O(n)

IMPORTANT:
- Calculate DP from right to left.
- Use prefix sums for O(1) range sums.
- Use long to avoid integer overflow.
- The subarray order is 1-indexed.
- LeetCode method return type is long.

KEY CONCEPTS:
- Partition DP
- Prefix Sum
- State Transition
- Optimal Substructure
*/
