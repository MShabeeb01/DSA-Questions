class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int totalTime = 0; // Accumulates seconds until person k finishes
        int target = tickets[k]; // Number of tickets person k needs

        for (int i = 0; i < tickets.length; i++) {
            if (i <= k) {
                totalTime += Math.min(tickets[i], target); // Counts full rounds up to k
            } else {
                totalTime += Math.min(tickets[i], target - 1); // Stops one round before k finishes
            }
        }

        return totalTime;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Problem Noted:
2073. Time Needed to Buy Tickets — Given a queue `tickets` where person `i`
wants `tickets[i]` tickets (1 ticket per second, going to the back if needed),
return the total time for person `k` to finish buying all their tickets[cite: 5].

Summary of the Approach:
Instead of simulating the queue second by second, we count how many tickets
each person `i` will actually buy before person `k` leaves. Person `k` takes
`target = tickets[k]` rounds. Anyone at or before `k` (`i <= k`) gets a turn
in all `target` rounds (capped by their own `tickets[i]`). Anyone after `k`
(`i > k`) only gets turns in the first `target - 1` rounds because the line
ends as soon as person `k` buys their final ticket.

--------------------------------------------------------------------------------

Line: class Solution {
What it does: Declares the LeetCode solution container class.

--------------------------------------------------------------------------------

Line: public int timeRequiredToBuy(int[] tickets, int k) {
What it does: Main solver method taking ticket counts and target index `k`,
returning total seconds elapsed.

--------------------------------------------------------------------------------

Line: int totalTime = 0;
What it does: Initializes the running total of seconds taken.

--------------------------------------------------------------------------------

Line: int target = tickets[k];
What it does: Stores how many tickets person `k` needs to finish.

--------------------------------------------------------------------------------

Line: for (int i = 0; i < tickets.length; i++) {
What it does: Iterates once through every person in the line.

--------------------------------------------------------------------------------

Line: if (i <= k) { totalTime += Math.min(tickets[i], target); }
What it does: For people at or ahead of `k`, adds `min(tickets[i], target)`
because they buy in every round up to person `k`'s final turn.

--------------------------------------------------------------------------------

Line: else { totalTime += Math.min(tickets[i], target - 1); }
What it does: For people behind `k`, adds `min(tickets[i], target - 1)`
because they miss the final round once `k` finishes.

--------------------------------------------------------------------------------

Line: return totalTime;
What it does: Returns the total time in seconds.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example: tickets = [2, 3, 2], k = 2
target = tickets[2] = 2
Expected output: 6[cite: 5]

Initial: totalTime = 0
Line view: [0:2, 1:3, 2:2]  (k is index 2)

--- Step 1: i = 0, tickets[0] = 2 ---
  * Tested: i <= k (0 <= 2) -> TRUE.
  * Contribution: min(2, 2) = 2.
  * Added: totalTime = 0 + 2 = 2.
  * State: totalTime = 2

--- Step 2: i = 1, tickets[1] = 3 ---
  * Tested: i <= k (1 <= 2) -> TRUE.
  * Contribution: min(3, 2) = 2.
  * Added: totalTime = 2 + 2 = 4.
  * State: totalTime = 4

--- Step 3: i = 2, tickets[2] = 2 ---
  * Tested: i <= k (2 <= 2) -> TRUE.
  * Contribution: min(2, 2) = 2.
  * Added: totalTime = 4 + 2 = 6.
  * State: totalTime = 6

--- Final Return ---
  * Loop done -> return totalTime = 6.

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * n = length of the `tickets` array

Time Complexity: O(n)
  * Single pass over `tickets`, doing O(1) work per person.

Space Complexity: O(1)
  * Uses only a few integer variables; no queue or extra array needed.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why is `i > k` capped at `target - 1` instead of `target`?
  * Spoken Answer: "Because the problem asks for the time until person `k`
    finishes. On person `k`'s final ticket, people behind `k` haven't gotten
    their `target`-th turn yet, so they can contribute at most `target - 1`."

Q2: How would a queue simulation compare to this?
  * Spoken Answer: "A queue simulates the exact wording of the problem in
    O(total tickets) time and O(n) space. This math pass gives the exact same
    answer in O(n) time and O(1) space."

Q3: What edge cases should we check?
  * Spoken Answer: "If `tickets[k] == 1`, `target - 1` is `0`, so everyone
    behind `k` adds `0` and only people `<= k` with `tickets[i] >= 1` add `1`,
    which still works cleanly."
*/
