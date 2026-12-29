class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>(); // Stores {row, col, time}
        boolean[][] visited = new boolean[rows][cols]; // Tracks queued/rotted cells
        int freshCount = 0; // Counts remaining fresh oranges

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c, 0}); // Multi-source BFS starts at time 0
                    visited[r][c] = true;
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }

        int ans = 0; // Maximum elapsed time
        int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}}; // Up, Right, Down, Left

        while (!queue.isEmpty()) {
            int[] curr = queue.poll(); // Pop {r, c, time} from front of queue
            int r = curr[0];
            int c = curr[1];
            int time = curr[2];
            ans = Math.max(ans, time);

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && !visited[nr][nc] && grid[nr][nc] == 1) {
                    visited[nr][nc] = true; // Mark before pushing to avoid duplicates
                    grid[nr][nc] = 2; // Fresh orange becomes rotten
                    freshCount--;
                    queue.offer(new int[]{nr, nc, time + 1}); // Push to back of queue
                }
            }
        }

        return freshCount == 0 ? ans : -1; // -1 if any fresh orange could not be reached
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Problem Noted:
994. Rotting Oranges — Given an `m x n` grid where `0` is empty, `1` is a
fresh orange, and `2` is a rotten orange, every minute any fresh orange
4-directionally adjacent to a rotten orange becomes rotten. Return the minimum
minutes until no fresh oranges remain, or `-1` if impossible[cite: 9].

Summary of the Approach:
We use Multi-Source Breadth-First Search (BFS) with a queue storing
`{row, col, time}`[cite: 9]. First, all initially rotten oranges (`2`) are
pushed at `time = 0`, and we count how many fresh oranges (`1`) exist. Then,
each popped rotten orange infects valid unvisited 4-directional neighbors at
`time + 1`, updating `ans = max(ans, time)`[cite: 9]. At the end, if
`freshCount == 0`, we return `ans`; otherwise `-1`.

=== [Function: orangesRotting(int[][] grid)] ===

Line: int rows = grid.length; int cols = grid[0].length;
What it does: Stores the grid dimensions so boundary checks stay clean.

--------------------------------------------------------------------------------

Line: Queue<int[]> queue = new ArrayDeque<>();
What it does: Creates a FIFO queue holding `{row, col, minute}` tuples for
multi-source BFS[cite: 9].

--------------------------------------------------------------------------------

Line: boolean[][] visited = new boolean[rows][cols];
What it does: Tracks cells already added to the queue so no orange is
processed twice[cite: 9].

--------------------------------------------------------------------------------

Line: int freshCount = 0;
What it does: Keeps track of how many fresh oranges still need to rot.

--------------------------------------------------------------------------------

Line: for (int r = 0; r < rows; r++) { for (int c = 0; c < cols; c++) { ... } }
What it does: Scans the grid once to enqueue all starting rotten oranges at
time `0` and count total fresh oranges[cite: 9].

--------------------------------------------------------------------------------

Line: int ans = 0; int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
What it does: Initializes the answer clock and defines the 4 neighbor moves
(up, right, down, left) matching the 4 `if` checks on the board[cite: 9].

--------------------------------------------------------------------------------

Line: while (!queue.isEmpty()) {
What it does: Continues spreading rot minute by minute until no more cells
can be infected[cite: 9].

--------------------------------------------------------------------------------

Line: int[] curr = queue.poll();
What it does: Removes the oldest `{r, c, time}` entry from the front of the
queue[cite: 9].

--------------------------------------------------------------------------------

Line: ans = Math.max(ans, time);
What it does: Updates the maximum time reached so far[cite: 9].

--------------------------------------------------------------------------------

Line: for (int[] d : dirs) { ... }
What it does: Checks all 4 neighbors; if in bounds, unvisited, and fresh
(`1`), marks visited, turns it rotten (`2`), decrements `freshCount`, and
pushes `{nr, nc, time + 1}` to the back of the queue[cite: 9].

--------------------------------------------------------------------------------

Line: return freshCount == 0 ? ans : -1;
What it does: Returns total minutes if all fresh oranges rotted, or `-1` if
any remained isolated.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example (from the slide):
grid =
  [2, 1, 1]
  [1, 1, 0]
  [0, 1, 1]
Expected output: 4[cite: 9]

Initial scan:
  * Rotten at (0,0) -> push (0,0,t=0), visited[0][0] = true.
  * Fresh count = 6.
  * Queue (FRONT -> BACK): [(0,0,0)]

--- Minute 0 -> Pop (0,0,0), ans = 0 ---
  * Neighbors checked:
      - Up (-1,0): out of bounds
      - Right (0,1): fresh -> rot (0,1)=2, freshCount=5, push (0,1,1)
      - Down (1,0): fresh -> rot (1,0)=2, freshCount=4, push (1,0,1)
      - Left (0,-1): out of bounds
  * Queue after pop+push: FRONT <-- [ X (0,0,0) | (0,1,1) | (1,0,1) ] <-- BACK

--- Minute 1 -> Pop (0,1,1), ans = 1 ---
  * Infects (0,2) -> freshCount=3, push (0,2,2)
  * Infects (1,1) -> freshCount=2, push (1,1,2)
  * Queue: [(1,0,1), (0,2,2), (1,1,2)]

--- Minute 1 -> Pop (1,0,1), ans = 1 ---
  * (2,0) is 0 (empty); (1,1) already visited.
  * Queue: [(0,2,2), (1,1,2)]

--- Minute 2 -> Pop (0,2,2), ans = 2 ---
  * No new fresh neighbors.
  * Queue: [(1,1,2)]

--- Minute 2 -> Pop (1,1,2), ans = 2 ---
  * Infects (2,1) -> freshCount=1, push (2,1,3)
  * Queue: [(2,1,3)]

--- Minute 3 -> Pop (2,1,3), ans = 3 ---
  * Infects (2,2) -> freshCount=0, push (2,2,4)
  * Queue: [(2,2,4)]

--- Minute 4 -> Pop (2,2,4), ans = 4 ---
  * No new fresh neighbors.
  * Queue: [] (empty)

--- Final Return ---
  * freshCount == 0 -> return ans = 4.

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * m = number of rows in `grid`
  * n = number of columns in `grid`

Time Complexity: O(m * n)
  * Each cell is visited during the initial scan and pushed/popped from the
    queue at most once.

Space Complexity: O(m * n)
  * In the worst case (all oranges rotten initially), `queue` and `visited`
    can hold up to `m * n` cells.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why is this Multi-Source BFS instead of running BFS from each rotten orange?
  * Spoken Answer: "Running separate BFS calls can overestimate minutes
    because two rotten sources can reach a fresh orange at different times,
    and it wastes time re-traversing cells. Starting all `2`s in the queue at
    `t = 0` spreads waves simultaneously."

Q2: Why do we need `freshCount` (or a final grid check)?
  * Spoken Answer: "BFS stops when the queue empties, even if an isolated
    fresh orange behind `0`s was never reached. Checking `freshCount == 0`
    catches that case and returns `-1`."

Q3: Can we avoid the `visited` array?
  * Spoken Answer: "Yes, by mutating `grid[nr][nc] = 2` directly as soon as
    we enqueue it, though keeping `visited` (as in the lecture notes) is
    super clear if you aren't allowed to modify input."
*/
