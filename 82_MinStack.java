class MinStack {
    private Deque<int[]> stack; // Stores [val, minVal] pairs

    public MinStack() {
        stack = new ArrayDeque<>(); // Initialize empty stack
    }

    public void push(int val) {
        if (stack.isEmpty()) {
            stack.push(new int[]{val, val}); // First element is its own min
        } else {
            int minVal = Math.min(val, stack.peek()[1]); // Best min so far
            stack.push(new int[]{val, minVal}); // Store value and running min
        }
    }

    public void pop() {
        stack.pop(); // Remove top [val, minVal] pair
    }

    public int top() {
        return stack.peek()[0]; // Return top value
    }

    public int getMin() {
        return stack.peek()[1]; // Return minimum value in O(1)
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Problem Noted:
155. Min Stack — Design a stack supporting `push`, `pop`, `top`, and
`getMin` in O(1) time[cite: 8].

Summary of the Approach:
Instead of storing only `val`, each stack entry stores a pair `[val, minVal]`
representing the value pushed and the minimum value in the stack up to that
point[cite: 8]. Because every snapshot remembers its own minimum, `getMin()`
is always just the top entry's second number in O(1) time[cite: 8].

=== [Class & Fields] ===

Line: class MinStack {
What it does: Declares LeetCode's MinStack class[cite: 8].

--------------------------------------------------------------------------------

Line: private Deque<int[]> stack;
What it does: Holds pairs of `[val, minVal]` where the top of the stack is
always on the right/front of our trace.

=== [Function: MinStack()] ===

Line: stack = new ArrayDeque<>();
What it does: Creates an empty stack when a new `MinStack` object is made.

=== [Function: push(int val)] ===

Line: if (stack.isEmpty()) { stack.push(new int[]{val, val}); }
What it does: If the stack is empty, pushes `val` as both value and minimum.

--------------------------------------------------------------------------------

Line: else { int minVal = Math.min(val, stack.peek()[1]); stack.push(new int[]{val, minVal}); }
What it does: Compares `val` against the previous minimum (`stack.peek()[1]`),
picks the smaller one, and pushes `[val, minVal]`.

=== [Function: pop()] ===

Line: stack.pop();
What it does: Removes the top `[val, minVal]` pair, automatically restoring
the previous minimum underneath.

=== [Function: top()] ===

Line: return stack.peek()[0];
What it does: Returns the actual pushed value at the top of the stack.

=== [Function: getMin()] ===

Line: return stack.peek()[1];
What it does: Returns the minimum value stored at the top of the stack in O(1).

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example operations: push(-2), push(0), push(-3), getMin(), pop(), top(), getMin()
Stack box format: [ [val, min], ... ]  --> TOP is on the right

--- Step 1: push(-2) ---
  * Tested: stack is empty -> minVal = -2.
  * Added to TOP: [-2, -2]
  * Stack: [[-2, -2]]

--- Step 2: push(0) ---
  * Tested: min(-2, 0) = -2.
  * Added to TOP: [0, -2]
  * Stack: [[-2, -2], [0, -2]]

--- Step 3: push(-3) ---
  * Tested: min(-2, -3) = -3.
  * Added to TOP: [-3, -3]
  * Stack: [[-2, -2], [0, -2], [-3, -3]]

--- Step 4: getMin() ---
  * Tested: peek()[1] -> returns -3.
  * Stack: [[-2, -2], [0, -2], [-3, -3]]

--- Step 5: pop() ---
  * Deleted from TOP: [-3, -3]
      [[-2, -2], [0, -2], X [-3, -3]] --> TOP
  * Stack now: [[-2, -2], [0, -2]]

--- Step 6: top() ---
  * Tested: peek()[0] -> returns 0.
  * Stack: [[-2, -2], [0, -2]]

--- Step 7: getMin() ---
  * Tested: peek()[1] -> returns -2.
  * Stack: [[-2, -2], [0, -2]]

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * n = number of elements currently in the stack

Time Complexity: O(1) for `push`, `pop`, `top`, and `getMin`
  * Every operation only reads or writes the top of the stack.

Space Complexity: O(n)
  * Each of the n elements stores a 2-integer pair `[val, minVal]`.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Can you optimize space using a single stack of `long` or an encoded diff?
  * Spoken Answer: "Yes—you can push a single stack and store an encoded
    value or `min` delta when a new minimum arrives, cutting constant pair
    overhead, though the `[val, min]` pair approach is much cleaner and less
    error-prone under interview pressure."

Q2: Why is storing `minVal` with every element safer than a separate `minStack`
    that only pushes on new minimums?
  * Spoken Answer: "With a paired snapshot, you never have to worry about
    duplicate minimums or forgetting whether to pop `minStack`—popping the
    top entry always restores the exact prior minimum."

Q3: What happens if `pop()` or `top()` is called on an empty stack?
  * Spoken Answer: "LeetCode guarantees valid calls in constraints, so in
    standard solutions we don't add extra exceptions; in production code, I'd
    guard with `isEmpty()` checks."
*/
