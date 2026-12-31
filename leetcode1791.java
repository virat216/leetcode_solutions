/*
============================================================
LEETCODE 1791: FIND CENTER OF STAR GRAPH
============================================================

1. PROBLEM UNDERSTANDING

We are given an undirected star graph.

A star graph contains:
- One central node.
- All other nodes are directly connected to the center.

Our task is to find and return the central node.

------------------------------------------------------------

2. CORE INTUITION

The central node is connected to every other node.

Therefore, it must appear in every edge.

Instead of checking all edges, we only need to compare
the first two edges.

The common node between these two edges is the center.

------------------------------------------------------------

3. OPTIMAL APPROACH

Step 1: Store both nodes of the first edge.

Step 2: Store both nodes of the second edge.

Step 3: Check whether the first node of the first edge
        appears in the second edge.

Step 4: If it appears, return that node.

Step 5: Otherwise, return the second node of the
        first edge.

------------------------------------------------------------

4. DRY RUN

Input:
edges = [[1,2], [2,3], [4,2]]

First edge  = [1,2]
Second edge = [2,3]

a = 1, b = 2
c = 2, d = 3

Condition:
a == c || a == d

1 == 2 || 1 == 3
false || false
false

Therefore, return b = 2.

Output: 2

------------------------------------------------------------

5. WHY DOES THIS APPROACH WORK?

The center of a star graph must be present in every edge.

Since the first two edges share exactly one node,
that common node can only be the center.

Hence, checking just two edges is sufficient.

------------------------------------------------------------

6. COMPLEXITY ANALYSIS

Time Complexity: O(1)

We inspect only the first two edges.
No graph traversal is required.

Space Complexity: O(1)

We use only four integer variables.
No additional data structure is required.

------------------------------------------------------------

7. IMPORTANT TAKEAWAY

Whenever a graph problem provides a special structure,
look for mathematical properties before applying
DFS, BFS, or an adjacency list.

A useful observation can sometimes eliminate
the need to traverse the graph entirely.

PATTERN:
Graph Properties + Observation + Greedy Reasoning

============================================================
*/

public class Main {

    public static int findCenter(int[][] edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        return (a == c || a == d) ? a : b;
    }

    public static void main(String[] args) {

        int[][] edges = {
            {1, 2},
            {2, 3},
            {4, 2}
        };

        System.out.println(findCenter(edges));
    }
}
