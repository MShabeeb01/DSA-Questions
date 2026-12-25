class Solution {
    public int celebrity(int[][] mat) {
        int n = mat.length;
        Stack<Integer> stack = new Stack<>(); // Holds candidate people

        for (int i = 0; i < n; i++) {
            stack.push(i); // Everyone starts as a candidate
        }

        while (stack.size() > 1) {
            int a = stack.pop(); // Pick first candidate
            int b = stack.pop(); // Pick second candidate

            if (mat[a][b] == 1) {
                stack.push(b); // a knows b, so a cannot be celebrity
            } else {
                stack.push(a); // a does not know b, so b cannot be celebrity
            }
        }

        if (stack.isEmpty()) {
            return -1; // No candidate left
        }

        int candidate = stack.pop(); // Only remaining candidate

        for (int i = 0; i < n; i++) {
            if (i == candidate) {
                continue; // Skip self
            }
            if (mat[candidate][i] == 1 || mat[i][candidate] == 0) {
                return -1; // Fails celebrity conditions
            }
        }

        return candidate; // Confirmed celebrity
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Problem Noted:
Celebrity Problem — Given an n x n matrix `arr` where `arr[i][j] == 1` means
person `i` knows person `j`, find the celebrity (known by everyone else, knows
no one). Return the index of the celebrity, or -1 if none exists.

Summary of the Approach:
We use a stack-based elimination tournament. In every pair `(a, b)`, at least
one person cannot be the celebrity: if `a` knows `b`, `a` is out; otherwise,
`b` is out. After eliminating everyone down to 1 candidate, we run a final
verification pass to make sure that candidate knows nobody and everyone knows
them.

--------------------------------------------------------------------------------

Line: class Solution {
What it does: Declares the solution container class.

--------------------------------------------------------------------------------

Line: public int celebrity(int[][] mat) {
What it does: Main solver method taking the n x n acquaintance matrix and
returning the celebrity index or -1.

--------------------------------------------------------------------------------

Line: int n = mat.length;
What it does: Stores the number of people in the group.

--------------------------------------------------------------------------------

Line: Stack<Integer> stack = new Stack<>();
What it does: Creates a stack to track surviving celebrity candidates.

--------------------------------------------------------------------------------

Line: for (int i = 0; i < n; i++) { stack.push(i); }
What it does: Pushes all person indices 0..n-1 onto the stack initially.

--------------------------------------------------------------------------------

Line: while (stack.size() > 1) {
What it does: Keeps pairing off and eliminating candidates until at most one
person remains.

--------------------------------------------------------------------------------

Line: int a = stack.pop(); int b = stack.pop();
What it does: Removes the top two candidates from the stack to compare them.

--------------------------------------------------------------------------------

Line: if (mat[a][b] == 1) { stack.push(b); } else { stack.push(a); }
What it does: Eliminates `a` if `a` knows `b` (keeping `b`), or eliminates `b`
if `a` does not know `b` (keeping `a`).

--------------------------------------------------------------------------------

Line: if (stack.isEmpty()) { return -1; }
What it does: Guard check in case no candidate survives.

--------------------------------------------------------------------------------

Line: int candidate = stack.pop();
What it does: Extracts the single remaining candidate for verification.

--------------------------------------------------------------------------------

Line: for (int i = 0; i < n; i++) {
What it does: Loops through every person to verify the candidate's row and
column.

--------------------------------------------------------------------------------

Line: if (i == candidate) { continue; }
What it does: Ignores the diagonal self-check.

--------------------------------------------------------------------------------

Line: if (mat[candidate][i] == 1 || mat[i][candidate] == 0) { return -1; }
What it does: Rejects the candidate if they know someone (`mat[candidate][i] == 1`)
or if someone does not know them (`mat[i][candidate] == 0`).

--------------------------------------------------------------------------------

Line: return candidate;
What it does: Returns the verified celebrity index.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example: arr = [[0,1,0], [0,0,0], [0,1,0]], n = 3
Expected output: 1 (person 1 is known by 0 and 2, and knows nobody)

--- Setup ---
  * Push 0, 1, 2 to stack.
  * Stack: [0, 1, 2]  <-- TOP is 2

--- Elimination Round 1 ---
  * Popped from TOP: b = 2, then a = 1
      stack: [0, X 1, X 2] --> TOP  => stack: [0]
  * Tested: mat[1][2] == 1? No (0).
  * Added to TOP: push 1 -> stack: [0, 1]

--- Elimination Round 2 ---
  * Popped from TOP: b = 1, then a = 0
      stack: [X 0, X 1] --> TOP  => stack: []
  * Tested: mat[0][1] == 1? Yes (1).
  * Added to TOP: push 1 -> stack: [1]

--- Verification Phase (candidate = 1) ---
  * i = 0: mat[1][0] == 0 and mat[0][1] == 1 -> OK
  * i = 1: skipped
  * i = 2: mat[1][2] == 0 and mat[2][1] == 1 -> OK

--- Final Return ---
  * Return 1.

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * n = number of people (dimensions of the n x n matrix)

Time Complexity: O(n)
  * Elimination does n - 1 comparisons, and verification checks n - 1 rows
    and columns, so total operations are linear in n.

Space Complexity: O(n)
  * The explicit stack holds up to n candidate indices at the start.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Can you solve this in O(1) auxiliary space instead of using a stack?
  * Spoken Answer: "Yes, with two pointers: start with left = 0 and right = n - 1.
    If mat[left][right] == 1, increment left; otherwise decrement right. At
    the end, verify the surviving pointer with the same row/column check."

Q2: Why is the verification loop mandatory after elimination?
  * Spoken Answer: "Elimination only proves that everyone else was ruled out,
    not that the last survivor actually satisfies both rules—for example, if
    nobody knows them or they know someone."

Q3: What if the input is a `knows(a, b)` API instead of a matrix?
  * Spoken Answer: "The exact same algorithm works and minimizes API calls
    to O(n) instead of O(n^2)."
*/
