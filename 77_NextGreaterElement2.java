class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1); // Default to -1 if no greater element exists
        Deque<Integer> stack = new ArrayDeque<>(); // Monotonic stack storing indices

        for (int i = 2 * n - 1; i >= 0; i--) {
            int idx = i % n; // Wrap around to simulate circular array

            while (!stack.isEmpty() && nums[stack.peek()] <= nums[idx]) {
                stack.pop(); // Remove smaller or equal candidates
            }

            if (!stack.isEmpty()) {
                res[idx] = nums[stack.peek()]; // Top of stack is next greater element
            }

            stack.push(idx); // Push current index as a future candidate
        }

        return res;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Summary of the Approach:
We use a monotonic decreasing stack (storing indices) and scan the array
backward twice using `i % n` to simulate the circular wrap-around. Any element
on top of the stack that is `<=` the current number can never be a "next
greater" answer for anything to the left, so we pop it. The surviving stack
top is the answer.

--------------------------------------------------------------------------------

Line: class Solution {
What it does: Declares the LeetCode solution class.

--------------------------------------------------------------------------------

Line: public int[] nextGreaterElements(int[] nums) {
What it does: Main solver method taking circular array nums and returning the
next greater element for each index.

--------------------------------------------------------------------------------

Line: int n = nums.length;
What it does: Stores the length of nums for reuse.

--------------------------------------------------------------------------------

Line: int[] res = new int[n];
What it does: Allocates the output array to hold answers for each index.

--------------------------------------------------------------------------------

Line: Arrays.fill(res, -1);
What it does: Initializes every answer to -1 so any index with no greater
element already has the right default.

--------------------------------------------------------------------------------

Line: Deque<Integer> stack = new ArrayDeque<>();
What it does: Creates a fast stack holding indices of candidate greater
elements in decreasing value order.

--------------------------------------------------------------------------------

Line: for (int i = 2 * n - 1; i >= 0; i--) {
What it does: Iterates backward through two virtual copies of the array so
elements near the end can look around to the front.

--------------------------------------------------------------------------------

Line: int idx = i % n;
What it does: Maps virtual index i back into the valid range [0, n - 1].

--------------------------------------------------------------------------------

Line: while (!stack.isEmpty() && nums[stack.peek()] <= nums[idx]) {
What it does: Checks if the top candidate is smaller than or equal to
nums[idx]; if so, it cannot be a strictly greater element.

--------------------------------------------------------------------------------

Line: stack.pop();
What it does: Removes the unusable candidate index from the top of the stack.

--------------------------------------------------------------------------------

Line: if (!stack.isEmpty()) { res[idx] = nums[stack.peek()]; }
What it does: Records the nearest greater value currently sitting at the top
of the stack.

--------------------------------------------------------------------------------

Line: stack.push(idx);
What it does: Adds the current index to the stack so earlier elements can
use it as a candidate.

--------------------------------------------------------------------------------

Line: return res;
What it does: Returns the completed next-greater-element array.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example: nums = [1, 2, 1], n = 3
Expected output: [2, -1, 2]
Initial: res = [-1, -1, -1], stack = [] (TOP is on the right)

--- Step 1: i = 5, idx = 2, nums[2] = 1 ---
  * Tested: stack is empty -> no pops.
  * Answer check: stack empty -> res[2] stays -1.
  * Added to TOP of stack: 2 (val 1)
  * Stack: [2]  --> res: [-1, -1, -1]

--- Step 2: i = 4, idx = 1, nums[1] = 2 ---
  * Tested & Popped from TOP:
      1) top is 2 (val 1 <= 2) -> DELETE FROM TOP!
         stack: [X 2] --> TOP  => stack: []
  * Answer check: stack empty -> res[1] stays -1.
  * Added to TOP of stack: 1 (val 2)
  * Stack: [1]  --> res: [-1, -1, -1]

--- Step 3: i = 3, idx = 0, nums[0] = 1 ---
  * Tested: top is 1 (val 2 > 1) -> no pops.
  * Answer check: res[0] = nums[1] = 2.
  * Added to TOP of stack: 0 (val 1)
  * Stack: [1, 0]  --> res: [2, -1, -1]

--- Step 4: i = 2, idx = 2, nums[2] = 1 ---
  * Tested & Popped from TOP:
      1) top is 0 (val 1 <= 1) -> DELETE FROM TOP!
         stack: [1, X 0] --> TOP  => stack: [1]
      2) top is 1 (val 2 > 1) -> stop popping.
  * Answer check: res[2] = nums[1] = 2.
  * Added to TOP of stack: 2 (val 1)
  * Stack: [1, 2]  --> res: [2, -1, 2]

--- Step 5: i = 1, idx = 1, nums[1] = 2 ---
  * Tested & Popped from TOP:
      1) top is 2 (val 1 <= 2) -> DELETE FROM TOP!
         stack: [1, X 2] --> TOP  => stack: [1]
      2) top is 1 (val 2 <= 2) -> DELETE FROM TOP!
         stack: [X 1] --> TOP  => stack: []
  * Answer check: stack empty -> res[1] stays -1.
  * Added to TOP of stack: 1 (val 2)
  * Stack: [1]  --> res: [2, -1, 2]

--- Step 6: i = 0, idx = 0, nums[0] = 1 ---
  * Tested: top is 1 (val 2 > 1) -> no pops.
  * Answer check: res[0] = nums[1] = 2.
  * Added to TOP of stack: 0 (val 1)
  * Stack: [1, 0]  --> res: [2, -1, 2]

--- Final Return ---
  * Return res = [2, -1, 2].

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * n = length of the input array nums

Time Complexity: O(n)
  * The loop runs 2n times, and each index is pushed onto and popped from the
    stack at most once across the entire run (amortized O(1) per element).

Space Complexity: O(n)
  * The stack can store up to n indices at once (excluding the output array
    res, which is required for the return value).

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why store indices in the stack instead of the actual values?
  * Spoken Answer: "Indices still let me look up the value via nums[idx],
    and they tell me exact positions if a follow-up asks for distance or
    index-based output."

Q2: Why do we use `<=` instead of `<` in the while loop?
  * Spoken Answer: "The problem asks for the next strictly greater element.
    If an equal value stays on the stack, it could falsely count as greater,
    and popping duplicates keeps the stack cleaner."

Q3: Could you do this with a forward pass instead of going backward?
  * Spoken Answer: "Yes—in a forward pass, you push unresolved indices and
    pop them when a larger number arrives to fill their answers. Going
    backward is nice because you can read the answer directly from the stack
    top on the spot."
*/
