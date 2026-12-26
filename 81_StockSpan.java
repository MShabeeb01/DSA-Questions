class Solution {
    public int[] calculateSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // Stores indices of previous higher prices

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
                stack.pop(); // Pop days whose price is <= today's price
            }

            if (stack.isEmpty()) {
                span[i] = i + 1; // No higher price before today
            } else {
                span[i] = i - stack.peek(); // Distance to previous higher day
            }

            stack.push(i); // Push today's index as a candidate for future days
        }

        return span;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Problem Noted:
Stock Span Problem (LeetCode 901 equivalent in array form) — Given daily
prices, find for each day `i` the number of consecutive days up to and
including `i` (going backward) where the price was `<= prices[i]`.

Summary of the Approach:
We use a monotonic decreasing stack that stores indices of days with higher
prices. For each day `i`, we pop any index on top of the stack whose price is
`<= prices[i]` because those days are absorbed into today's span. Then the
top of the stack is the nearest previous day with a strictly greater price
(`prevHigh`). If the stack is empty, `span[i] = i + 1`; otherwise
`span[i] = i - stack.peek()`.

=== [Function: calculateSpan(int[] prices)] ===

Line: int n = prices.length;
What it does: Stores the number of days in the `prices` array.

--------------------------------------------------------------------------------

Line: int[] span = new int[n];
What it does: Allocates the output array where `span[i]` holds the answer for
day `i`.

--------------------------------------------------------------------------------

Line: Deque<Integer> stack = new ArrayDeque<>();
What it does: Creates a stack holding day indices in decreasing order of
their prices.

--------------------------------------------------------------------------------

Line: for (int i = 0; i < n; i++) {
What it does: Iterates day by day from left to right (`0` to `n - 1`).

--------------------------------------------------------------------------------

Line: while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
What it does: Checks if the most recent stored day has a price less than or
equal to today's price; if so, keeps looping to remove it.

--------------------------------------------------------------------------------

Line: stack.pop();
What it does: Removes the absorbed day index from the top of the stack.

--------------------------------------------------------------------------------

Line: if (stack.isEmpty()) { span[i] = i + 1; }
What it does: No earlier day had a strictly higher price, so every day from
`0` through `i` is part of the span.

--------------------------------------------------------------------------------

Line: else { span[i] = i - stack.peek(); }
What it does: Subtracts the index of the nearest previous higher day from `i`
to get the consecutive span length.

--------------------------------------------------------------------------------

Line: stack.push(i);
What it does: Pushes today's index onto the stack so future days can compare
against it.

--------------------------------------------------------------------------------

Line: return span;
What it does: Returns the completed stock span array.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example: prices = [100, 80, 60, 70, 60, 75, 85]
Expected output: [1, 1, 1, 2, 1, 4, 6]
Stack box format: [ idx(price), ... ]  --> TOP is on the right

--- Step 1: i = 0, price = 100 ---
  * Pop check: stack empty -> no pops.
  * Span: stack empty -> span[0] = 0 + 1 = 1.
  * Push: 0(100)
  * Stack: [0(100)]   |   span: [1, 0, 0, 0, 0, 0, 0]

--- Step 2: i = 1, price = 80 ---
  * Pop check: top is 0(100) > 80 -> no pops.
  * Span: i - top = 1 - 0 = 1.
  * Push: 1(80)
  * Stack: [0(100), 1(80)]   |   span: [1, 1, 0, 0, 0, 0, 0]

--- Step 3: i = 2, price = 60 ---
  * Pop check: top is 1(80) > 60 -> no pops.
  * Span: i - top = 2 - 1 = 1.
  * Push: 2(60)
  * Stack: [0(100), 1(80), 2(60)]   |   span: [1, 1, 1, 0, 0, 0, 0]

--- Step 4: i = 3, price = 70 ---
  * Pop check:
      1) top is 2(60) <= 70 -> POP!
         [0(100), 1(80), X 2(60)] --> TOP  => [0(100), 1(80)]
      2) top is 1(80) > 70 -> stop.
  * Span: i - top = 3 - 1 = 2.
  * Push: 3(70)
  * Stack: [0(100), 1(80), 3(70)]   |   span: [1, 1, 1, 2, 0, 0, 0]

--- Step 5: i = 4, price = 60 ---
  * Pop check: top is 3(70) > 60 -> no pops.
  * Span: i - top = 4 - 3 = 1.
  * Push: 4(60)
  * Stack: [0(100), 1(80), 3(70), 4(60)]   |   span: [1, 1, 1, 2, 1, 0, 0]

--- Step 6: i = 5, price = 75 ---
  * Pop check:
      1) top is 4(60) <= 75 -> POP!
         [0(100), 1(80), 3(70), X 4(60)] --> TOP  => [0(100), 1(80), 3(70)]
      2) top is 3(70) <= 75 -> POP!
         [0(100), 1(80), X 3(70)] --> TOP  => [0(100), 1(80)]
      3) top is 1(80) > 70 -> stop.
  * Span: i - top = 5 - 1 = 4.
  * Push: 5(75)
  * Stack: [0(100), 1(80), 5(75)]   |   span: [1, 1, 1, 2, 1, 4, 0]

--- Step 7: i = 6, price = 85 ---
  * Pop check:
      1) top is 5(75) <= 85 -> POP!
         [0(100), 1(80), X 5(75)] --> TOP  => [0(100), 1(80)]
      2) top is 1(80) <= 85 -> POP!
         [0(100), X 1(80)] --> TOP  => [0(100)]
      3) top is 0(100) > 85 -> stop.
  * Span: i - top = 6 - 0 = 6.
  * Push: 6(85)
  * Stack: [0(100), 6(85)]   |   span: [1, 1, 1, 2, 1, 4, 6]

--- Final Return ---
  * Return span = [1, 1, 1, 2, 1, 4, 6].

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * n = number of days (length of `prices`)

Time Complexity: O(n)
  * Each index is pushed onto the stack once and popped at most once, so all
    `while`-loop pops across the entire run total at most `n`.

Space Complexity: O(n)
  * In the worst case (strictly decreasing prices), the stack holds all `n`
    indices at once (excluding the output array `span`).

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why use `<=` instead of `<` when popping from the stack?
  * Spoken Answer: "Stock span includes days with equal prices. Popping `<=`
    merges equal-price days into today's span and keeps the stack top strictly
    greater than today's price."

Q2: How does LeetCode 901 (Online Stock Span) differ from this array version?
  * Spoken Answer: "In the online version, prices arrive one call at a time via
    `next(price)`. You store pairs `(price, span)` or indices in a stack
    inside the class and compute the span on the fly in amortized O(1) time."

Q3: Why store indices instead of prices in the stack?
  * Spoken Answer: "We need the index to compute `i - stack.peek()` for the
    span distance, and we can still read the price via `prices[stack.peek()]`."
*/
