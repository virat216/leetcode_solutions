
/*
LEETCODE 2256: MINIMUM AVERAGE DIFFERENCE

PATTERN:
Prefix Sum + Running Sum

PROBLEM:
Find the index having the minimum absolute
difference between the average of the left
subarray and the average of the right subarray.

BRUTE FORCE:
- For every index, calculate left and right sums.
- Calculate both averages.
- Update minimum difference.
- Time: O(n^2)
- Space: O(1)

OPTIMAL APPROACH:

1. Calculate totalSum once.
2. Maintain prefixSum while traversing.
3. leftSum = prefixSum.
4. rightSum = totalSum - prefixSum.
5. Calculate both averages using integer division.
6. Calculate absolute difference.
7. Update answer if difference is strictly smaller.

FORMULAS:

leftAvg = prefixSum / (i + 1)

rightAvg = (totalSum - prefixSum) / (n - i - 1)

If i == n - 1:
rightAvg = 0

diff = Math.abs(leftAvg - rightAvg)

DRY RUN:

Input:
[2, 5, 3, 9, 5, 3]

Total sum = 27

Differences by index:
[3, 2, 2, 0, 1, 4]

Minimum difference = 0
Answer = 3

COMPLEXITY:
Time: O(n)
Auxiliary Space: O(1)

IMPORTANT:
- Use long for sums to prevent overflow.
- Handle the empty right subarray separately.
- Use diff < minDiff to preserve the
  smallest index in case of ties.

RELATED CONCEPTS:
- Prefix Sum
- Running Sum
- Integer Division
- Array Traversal
*/



class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum once
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;

        int answer = 0;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);

            long rightSum = totalSum - prefixSum;

            long rightAvg = (i == n - 1)
                    ? 0
                    : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
