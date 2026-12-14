import java.util.*;

public class Main {

    public static int countPyramids(int[][] grid) {

        int[][] reversed = reverseGrid(grid);

        return countNormalPyramids(grid)
             + countNormalPyramids(reversed);
    }

    private static int countNormalPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        int count = 0;

        for (int i = m - 2; i >= 0; i--) {

            for (int j = 1; j < n - 1; j++) {

                if (dp[i][j] == 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(
                            dp[i + 1][j],
                            dp[i + 1][j + 1]
                        )
                    );

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }

    private static int[][] reverseGrid(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] reversed = new int[m][n];

        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }

        return reversed;
    }

    public static void main(String[] args) {

        int[][] grid = {
            {0, 1, 1, 0},
            {1, 1, 1, 1}
        };

        System.out.println(countPyramids(grid));
    }
}


/*
LEETCODE 2088: COUNT FERTILE PYRAMIDS IN A LAND

PATTERN:
2D Dynamic Programming + Grid Traversal

PROBLEM:
Count all valid normal and inverse pyramids.
Every cell must be fertile (1).
A single cell is not a valid pyramid.

BRUTE FORCE:
- Treat every fertile cell as a possible apex.
- Try increasing pyramid heights.
- Check all required cells at each height.
- Repeat for inverse pyramids.
- Time: O(m * n * min(m,n)^2) approximately.

OPTIMAL APPROACH:

DP DEFINITION:
dp[i][j] = Maximum height of a pyramid
           with apex at cell (i,j).

NORMAL PYRAMID RECURRENCE:

dp[i][j] = 0, if grid[i][j] == 0

Otherwise, for an interior cell:

dp[i][j] = 1 + min(
    dp[i+1][j-1],
    dp[i+1][j],
    dp[i+1][j+1]
)

Traverse bottom-up.

INVERSE PYRAMID:
Reverse the grid vertically and apply
the same normal pyramid DP.

COUNT:
Each cell contributes dp[i][j] - 1.
Subtract 1 to exclude single-cell structures.

DRY RUN:
Input:
[[0,1,1,0],
 [1,1,1,1]]

Normal pyramids = 2
Inverse pyramids = 0

Answer = 2

COMPLEXITY:
Time: O(m * n)
Auxiliary Space: O(m * n)

IMPORTANT CONCEPTS:
- DP state represents maximum pyramid height.
- Minimum of three supporting cells determines
  how much the pyramid can grow.
- Reverse the grid to reuse the same logic
  for inverse pyramids.

RELATED PATTERNS:
- 2D DP
- Matrix Traversal
- Bottom-up DP
- Grid Transformation
*/

