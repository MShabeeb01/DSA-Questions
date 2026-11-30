/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    // Check if a singly-linked list reads the same forward and backward
    public boolean isPalindrome(ListNode head) {
        // Empty list or single node is always a palindrome
        if (head == null || head.next == null) {
            return true;
        }

        // Step 1: Move slow by 1 and fast by 2 to reach the middle
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half starting from slow
        ListNode prev = null;
        ListNode curr = slow;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }

        // Step 3: Compare first half (p1) and reversed second half (p2)
        ListNode p1 = head;
        ListNode p2 = prev;
        while (p2 != null) {
            if (p1.val != p2.val) {
                return false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        return true;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

APPROACH SUMMARY:
A palindrome reads the same forwards and backwards (like 1 -> 2 -> 2 -> 1). In a
singly-linked list, we cannot walk backwards directly from the tail. Instead, we
use a 3-step in-place pointer approach:
1. Two pointers (slow and fast): `fast` moves two steps at a time while `slow`
   moves one step at a time. When `fast` hits the end, `slow` is right around
   the middle.
2. Pointer reversal: We flip the `next` links of the second half of the list so
   it points backwards toward the middle.
3. Two-pointer comparison: One pointer starts at `head` (front) and another
   starts at `prev` (end of original list, now the start of the reversed second
   half). We walk both forward and compare values.

No extra arrays, stacks, or recursion are needed, so memory usage stays O(1).

--------------------------------------------------------------------------------
LINE-BY-LINE EXPLANATION:
--------------------------------------------------------------------------------

Line: class Solution {
What it does: Declares the main class required by LeetCode to hold the solution
method.

--------------------------------------------------------------------------------

Line: public boolean isPalindrome(ListNode head) {
What it does: Defines the entry method taking the first node (`head`) of the
linked list and returning `true` if it is a palindrome, or `false` otherwise.

--------------------------------------------------------------------------------

Line: if (head == null || head.next == null) { return true; }
What it does: Base case / edge case check. If the list is empty (`head == null`)
or has only one node (`head.next == null`), it is automatically a palindrome, so
we return `true` right away.

--------------------------------------------------------------------------------

Line: ListNode slow = head; ListNode fast = head;
What it does: Initializes two traversal pointers at the start of the list.
`slow` will walk 1 node per step; `fast` will walk 2 nodes per step.

--------------------------------------------------------------------------------

Line: while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
What it does: Finds the midpoint. As long as `fast` and `fast.next` exist,
`slow` advances by 1 node and `fast` jumps by 2 nodes. When the loop stops,
`slow` sits at the start of the second half (or exact middle for odd-length
lists).

--------------------------------------------------------------------------------

Line: ListNode prev = null; ListNode curr = slow;
What it does: Prepares to reverse the second half in place. `prev` tracks the
new previous node (starting as `null`), and `curr` starts at `slow`.

--------------------------------------------------------------------------------

Line: while (curr != null) {
What it does: Loops through every node in the second half until `curr` reaches
the end (`null`).

--------------------------------------------------------------------------------

Line: ListNode nextTemp = curr.next;
What it does: Saves `curr.next` before we overwrite it. Because we are about
to flip `curr.next` backwards, we would lose the rest of the list without this
temporary backup pointer.

--------------------------------------------------------------------------------

Line: curr.next = prev;
What it does: Flips the link direction so `curr` now points backwards to `prev`
instead of forwards to the next node.

--------------------------------------------------------------------------------

Line: prev = curr; curr = nextTemp;
What it does: Shifts both pointers forward one spot in the reversal process:
`prev` becomes the node we just reversed, and `curr` moves to the saved next
node.

--------------------------------------------------------------------------------

Line: ListNode p1 = head; ListNode p2 = prev;
What it does: Sets up comparison pointers after the `while (curr != null)` loop
finishes. `p1` starts at the beginning of the list (`head`), and `p2` starts at
`prev`, which is now the head of the reversed second half.

--------------------------------------------------------------------------------

Line: while (p2 != null) {
What it does: Compares nodes from the front (`p1`) and reversed back (`p2`)
until `p2` runs out of nodes. Stopping on `p2` naturally ignores the extra
middle node when the list has an odd number of elements.

--------------------------------------------------------------------------------

Line: if (p1.val != p2.val) { return false; }
What it does: Checks if the current pair of values does not match. If any pair
differs, the list is not a palindrome, so we immediately return `false`.

--------------------------------------------------------------------------------

Line: p1 = p1.next; p2 = p2.next;
What it does: Advances both `p1` and `p2` one step inward toward the center if
their values matched.

--------------------------------------------------------------------------------

Line: return true;
What it does: If the comparison loop finishes without finding any mismatch, all
checked pairs match and we return `true`.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

EXAMPLE INPUT:
head -> [1] -> [2] -> [2] -> [1] -> null
Indices:  0     1     2     3

--------------------------------------------------------------------------------
STEP 1: BASE CASE CHECK
--------------------------------------------------------------------------------
- Tested: `head == null || head.next == null`
- `head` is node `1` (not null) and `head.next` is node `2` (not null).
- Result: False, continue to midpoint search.

--------------------------------------------------------------------------------
STEP 2: FIND MIDDLE (SLOW & FAST POINTERS)
--------------------------------------------------------------------------------
Initial state:
  slow = [1] (idx 0)
  fast = [1] (idx 0)
  List: [1] -> [2] -> [2] -> [1] -> null
         ^
      slow,fast

Iteration 1:
- Checked condition: `fast != null && fast.next != null` -> `1 != null && 2 != null` (True).
- Added/moved: `slow` moves 1 step to `[2]` (idx 1); `fast` moves 2 steps to second `[2]` (idx 2).
- Current state:
  List: [1] -> [2] -> [2] -> [1] -> null
                ^      ^
              slow   fast

Iteration 2:
- Checked condition: `fast != null && fast.next != null` -> second `2 != null && 1 != null` (True).
- Added/moved: `slow` moves 1 step to second `[2]` (idx 2); `fast` moves 2 steps to `null`.
- Current state:
  List: [1] -> [2] -> [2] -> [1] -> null
                       ^             ^
                     slow          fast

Loop exit:
- Checked condition: `fast != null` -> `null != null` (False). Loop ends.
- `slow` is at second `[2]` (idx 2).

--------------------------------------------------------------------------------
STEP 3: REVERSE SECOND HALF (STARTING AT slow = second [2])
--------------------------------------------------------------------------------
Initial state:
  prev = null
  curr = second [2] (idx 2)

Iteration 1:
- Saved `nextTemp` = `[1]` (idx 3).
- Detached/rewired link: second `[2].next` changes from `[1]` to `prev` (`null`).
  Visual link update (removing forward link to [1], pointing back to null):
    Before: [2](idx 2) -> [1](idx 3) -> null
    After:  null <- [2](idx 2)    [1](idx 3) -> null
  (Note: No node is deleted from memory; only the forward pointer is redirected.)
- Advanced: `prev` becomes second `[2]` (idx 2); `curr` becomes `[1]` (idx 3).

Iteration 2:
- Saved `nextTemp` = `null`.
- Detached/rewired link: `[1](idx 3).next` changes from `null` to `prev` (second `[2]`).
  Visual link update:
    Before: null <- [2](idx 2)    [1](idx 3) -> null
    After:  null <- [2](idx 2) <- [1](idx 3)
  (Again, we are redirecting pointer links rather than deleting elements from a list.)
- Advanced: `prev` becomes `[1]` (idx 3); `curr` becomes `null`.

Loop exit:
- `curr == null`, so reversal finishes.
- Reversed second half head is `prev` = `[1]` (idx 3).
- First half remains: `[1](idx 0) -> [2](idx 1) -> [2](idx 2) -> null`
- Reversed second half chain: `[1](idx 3) -> [2](idx 2) -> null`

--------------------------------------------------------------------------------
STEP 4: COMPARE FIRST HALF (p1) AND REVERSED SECOND HALF (p2)
--------------------------------------------------------------------------------
Initial state:
  p1 = [1] (idx 0)
  p2 = [1] (idx 3)

Iteration 1:
- Tested: `p2 != null` (True) and `p1.val != p2.val` -> `1 != 1` (False, they match!).
- Moved: `p1` advances to `[2]` (idx 1); `p2` advances to second `[2]` (idx 2).

Iteration 2:
- Tested: `p2 != null` (True) and `p1.val != p2.val` -> `2 != 2` (False, they match!).
- Moved: `p1` advances to second `[2]` (idx 2); `p2` advances to `null`.

Loop exit:
- `p2 == null`, loop ends.
- Return `true`.

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

VARIABLES:
- n = total number of nodes in the linked list.

TIME COMPLEXITY: O(n)
- Finding the middle takes roughly n / 2 steps because `fast` moves two nodes at
  a time.
- Reversing the second half takes roughly n / 2 steps because it only visits the
  back half of the list.
- Comparing the two halves takes up to n / 2 steps.
- Adding them together gives about 1.5n steps. In Big-O notation, we drop
  constants, so the time complexity is O(n).

SPACE COMPLEXITY: O(1)
- We only create a handful of pointer variables (`slow`, `fast`, `prev`, `curr`,
  `nextTemp`, `p1`, `p2`).
- We do not allocate any new arrays, hash sets, stacks, or recursive call
  frames that grow with `n`. Thus, extra space is constant: O(1).

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Does reversing the second half modify the original input list, and how can
we restore it if needed?
Spoken Answer:
"Yes, it flips the `next` pointers of the second half in place, which changes
the original list structure. If the caller or interviewer requires the original
list to stay intact, I can run the same reversal loop on `prev` after finishing
the comparison to point those links back to normal before returning."

Q2: How does your code handle linked lists with an odd number of nodes vs. an
even number of nodes?
Spoken Answer:
"For an even list like 1 -> 2 -> 2 -> 1, `slow` lands at the start of the
second half, and both halves have length n / 2. For an odd list like
1 -> 2 -> 3 -> 2 -> 1, `slow` lands right on the middle node `3`, and we
reverse from `3` onwards (3 -> 2 -> 1). Because our comparison loop runs
`while (p2 != null)`, `p1` starts at `1` and `p2` starts at the last `1`. Once
`p2` finishes comparing the `2`s, `p2` hits `null` and stops before any
mismatch can happen on the shared center node `3`."

Q3: What is the trade-off between this O(1) space approach and copying values
into an array or list?
Spoken Answer:
"Copying values into an array or list makes checking symmetry very easy with two
indices, and it doesn't mutate the list, but it takes O(n) extra memory. This
pointer-reversal approach uses O(1) extra space, which is great for memory-
constrained environments, at the cost of slightly trickier pointer logic and
mutating the second half during execution."
================================================================================
*/
