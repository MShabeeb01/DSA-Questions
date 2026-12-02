class Solution {
    // Reverse nodes in-place from 1-indexed position left to right
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // Nothing to reverse if list is empty or range is a single node
        if (head == null || left == right) {
            return head;
        }

        // Dummy node avoids special cases when reversing starts at head (left == 1)
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Move leftPre to the node right before 'left' and curr to 'left'
        ListNode leftPre = dummy;
        ListNode curr = head;
        for (int i = 0; i < left - 1; i++) {
            leftPre = leftPre.next;
            curr = curr.next;
        }

        // Save sublist head (becomes reversed tail) and reverse (right - left + 1) nodes
        ListNode subListHead = curr;
        ListNode prev = null;
        for (int i = 0; i <= right - left; i++) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        // Stitch reversed middle section back between left prefix and right suffix
        leftPre.next = prev;
        subListHead.next = curr;

        return dummy.next;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

SUMMARY OF THE APPROACH:
This solution uses **in-place pointer reversal** with a **dummy node** (a fake
front node that simplifies edge cases). Instead of copying values into an array
or list, we flip the `.next` arrows of only the nodes between `left` and
`right`, then re-attach the front and back parts of the linked list.

--------------------------------------------------------------------------------

LINE-BY-LINE EXPLANATION:

Line: class Solution {
What it does: Defines the outer class required by LeetCode to hold the solution
method.

--------------------------------------------------------------------------------

Line: public ListNode reverseBetween(ListNode head, int left, int right) {
What it does: Starts the main method taking the head of a singly-linked list
and two 1-based positions, `left` and `right`, and returns the updated list
head.

--------------------------------------------------------------------------------

Line: if (head == null || left == right) { return head; }
What it does: Handles quick exit cases. If the list is empty (`head == null`)
or `left` equals `right` (a range of one node), no pointer changes are needed,
so it returns `head` immediately.

--------------------------------------------------------------------------------

Line: ListNode dummy = new ListNode(0); dummy.next = head;
What it does: Creates a dummy node with value `0` and points its `.next` to
`head`. This guarantees that even when `left == 1` (reversing from the very
first node), there is always a valid node before the reversal zone.

--------------------------------------------------------------------------------

Line: ListNode leftPre = dummy; ListNode curr = head;
What it does: Sets up two pointers. `leftPre` tracks the node right before the
section to reverse, and `curr` starts at `head` to walk into the start of the
reversal section.

--------------------------------------------------------------------------------

Line: for (int i = 0; i < left - 1; i++) { leftPre = leftPre.next; curr = curr.next; }
What it does: Moves both pointers forward `left - 1` times. When the loop ends,
`leftPre` sits right before position `left`, and `curr` sits right on position
`left`.

--------------------------------------------------------------------------------

Line: ListNode subListHead = curr; ListNode prev = null;
What it does: Saves `subListHead` pointing at the first node of the target
range (which will become the last node of that range after reversing), and sets
`prev` to `null` to start reversing pointers.

--------------------------------------------------------------------------------

Line: for (int i = 0; i <= right - left; i++) { ... }
What it does: Loops `right - left + 1` times—the exact number of nodes from
`left` to `right` inclusive. In each step, it saves `curr.next` in `nextNode`,
flips `curr.next` to point backward to `prev`, shifts `prev` forward to `curr`,
and moves `curr` forward to `nextNode`.

--------------------------------------------------------------------------------

Line: leftPre.next = prev; subListHead.next = curr;
What it does: Reconnects the reversed middle segment back into the full list.
`prev` is now the new front of the reversed segment, so `leftPre.next` points
to `prev`. `curr` is now the first unreversed node after `right`, so
`subListHead.next` points to `curr`.

--------------------------------------------------------------------------------

Line: return dummy.next;
What it does: Returns `dummy.next` as the true head of the updated list, which
works cleanly even if the original head node moved.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Input:
head = [1 -> 2 -> 3 -> 4 -> 5], left = 2, right = 4
Expected Output:
[1 -> 4 -> 3 -> 2 -> 5]

Note on pointer updates in linked lists:
We are not deleting nodes from memory or removing items from a list. Instead,
we are **detaching/overwriting old forward `.next` links** and **adding new
backward/reconnection `.next` links**.

---
SETUP PHASE:
- Dummy node created: dummy(0) -> 1 -> 2 -> 3 -> 4 -> 5 -> null
- Loop `i < left - 1` (`i < 1`) runs once (`i = 0`):
  - Added/moved: `leftPre` moves from dummy(0) to node 1; `curr` moves from node 1 to node 2.
  - Tested: `i = 0 < 1` is true; after increment `i = 1 < 1` is false, loop stops.
  - Deleted/removed: None.

Visual state after locating `leftPre`:
  dummy(0) -> [ 1 ] -> [ 2 ] -> [ 3 ] -> [ 4 ] -> [ 5 ] -> null
                ^        ^
             leftPre    curr

---
REVERSAL LOOP SETUP (before `i = 0`):
- `subListHead` points to node 2 (will become the tail of the reversed part).
- `prev` starts as `null`.
- Number of reversal steps needed: `right - left + 1 = 4 - 2 + 1 = 3` steps (`i = 0, 1, 2`).

---
ITERATION 1 (`i = 0`):
- Tested condition: `0 <= 2` is true.
- Saved: `nextNode` = node 3.
- Deleted/overwritten link: Old forward link `2 -> 3` is replaced.
- Added link: `2.next` points to `prev` (`null`).
- Pointer shifts: `prev` moves to node 2; `curr` moves to `nextNode` (node 3).

Visual state after `i = 0`:
  dummy(0) -> [ 1 ]    null <- [ 2 ]    [ 3 ] -> [ 4 ] -> [ 5 ] -> null
                ^                ^        ^
             leftPre         prev      curr
                          (subListHead)

---
ITERATION 2 (`i = 1`):
- Tested condition: `1 <= 2` is true.
- Saved: `nextNode` = node 4.
- Deleted/overwritten link: Old forward link `3 -> 4` is replaced.
- Added link: `3.next` points to `prev` (node 2).
- Pointer shifts: `prev` moves to node 3; `curr` moves to `nextNode` (node 4).

Visual state after `i = 1`:
  dummy(0) -> [ 1 ]    null <- [ 2 ] <- [ 3 ]    [ 4 ] -> [ 5 ] -> null
                ^                         ^        ^
             leftPre                   prev     curr
                          (subListHead)

---
ITERATION 3 (`i = 2`):
- Tested condition: `2 <= 2` is true.
- Saved: `nextNode` = node 5.
- Deleted/overwritten link: Old forward link `4 -> 5` is replaced.
- Added link: `4.next` points to `prev` (node 3).
- Pointer shifts: `prev` moves to node 4; `curr` moves to `nextNode` (node 5).

Visual state after `i = 2`:
  dummy(0) -> [ 1 ]    null <- [ 2 ] <- [ 3 ] <- [ 4 ]    [ 5 ] -> null
                ^                                  ^        ^
             leftPre                             prev     curr
                          (subListHead)

---
LOOP EXIT (`i = 3`):
- Tested condition: `3 <= 2` is false. Loop ends.
- Notice:
  - `prev` is at node 4 (the new head of the reversed `[4 -> 3 -> 2]` segment).
  - `subListHead` is still at node 2 (the new tail of the reversed segment).
  - `curr` is at node 5 (the start of the remaining right part).

---
RECONNECTION STEP:
- Added link 1: `leftPre.next = prev` connects node 1 -> node 4.
- Added link 2: `subListHead.next = curr` connects node 2 -> node 5.
- Deleted/unused reference: The old `null` link from node 2 is no longer needed because node 2 now points to node 5.

Final visual list returned (`dummy.next`):
  [ 1 ] -> [ 4 ] -> [ 3 ] -> [ 2 ] -> [ 5 ] -> null

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

TIME COMPLEXITY: O(n)
- What `n` is: `n` is the total number of nodes in the linked list.
- Why it is O(n): We walk through the list in a single pass. Moving to `left - 1`
  and reversing `right - left + 1` nodes together visit each node at most once,
  taking at most `n` steps (or up to `right` steps, which is less than or equal
  to `n`).

SPACE COMPLEXITY: O(1)
- What `n` is: `n` is the total number of nodes in the linked list.
- Why it is O(1): We only create one dummy node and a few pointer variables
  (`leftPre`, `curr`, `subListHead`, `prev`, `nextNode`). The extra memory stays
  constant regardless of whether the list has 5 nodes or 100,000 nodes.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. Question: Why do you use a `dummy` node here instead of just checking `if (left == 1)`?
   Spoken Answer: "Using a dummy node before `head` gives every node—including
   the original head—a previous node to attach to. That way I don't need a
   separate `if (left == 1)` branch to update `head`, which keeps the
   reconnection logic uniform and less error-prone."

2. Question: What edge cases should you test for this problem?
   Spoken Answer: "I'd check an empty list (`head == null`), a single-node
   list, `left == right` where nothing changes, `left == 1` where reversal
   starts at the head, and `right` equal to the list length where reversal ends
   at the very last node."

3. Question: How would you solve this if `left` or `right` could be out of bounds?
   Spoken Answer: "In standard LeetCode 92, `1 <= left <= right <= n` is
   guaranteed. If inputs could be out of bounds in an interview, I'd either
   clamp `left` and `right` to valid bounds or throw an
   `IllegalArgumentException` after checking the list length."
*/
