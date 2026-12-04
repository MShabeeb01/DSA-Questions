class Solution {
    // Rotate a singly-linked list to the right by k places (LeetCode 61)
    public ListNode rotateRight(ListNode head, int k) {
        // Handle empty list, single node, or zero rotation
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Find the last node (tail) and count total nodes
        ListNode tail = head;
        int length = 1;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Reduce k modulo length so extra full cycles do nothing
        k = k % length;
        if (k == 0) {
            return head;
        }

        // Connect tail to head to form a circle
        tail.next = head;

        // Move (length - k - 1) steps from head to reach the new tail
        int stepsToNewTail = length - k;
        ListNode newTail = head;
        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        // Set the new head and break the circular link
        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

SUMMARY OF THE APPROACH:
Instead of shifting nodes one by one k times (which would be slow if k is huge),
we turn the linked list into a circle and then cut it at the right spot.

Rotating a list of length n to the right by k steps means the last k nodes move
to the front, and the node right before those k nodes becomes the new end
(tail) of the list. First, we walk to the end to find both the tail and the
total length. Next, we use modulo (k % length) to strip out full rotations that
leave the list unchanged. Then we connect tail.next = head to make a ring, walk
to the new tail, save newTail.next as newHead, and set newTail.next = null to
open the ring back up into a normal linked list.


LINE-BY-LINE EXPLANATION:

Line: class Solution {
What it does:
Starts the class wrapper required by LeetCode to hold the solution method.

--------------------------------------------------------------------------------

Line: public ListNode rotateRight(ListNode head, int k) {
What it does:
Defines the main method that takes the starting node (head) of a linked list and
an integer k (number of right rotations), and returns the new head node.

--------------------------------------------------------------------------------

Line: if (head == null || head.next == null || k == 0) { return head; }
What it does:
Checks quick edge cases up front. If the list is empty (head == null), has only
one node (head.next == null), or needs 0 rotations (k == 0), rotating does not
change anything, so we return head right away.

--------------------------------------------------------------------------------

Line: ListNode tail = head; int length = 1;
What it does:
Starts a pointer called tail at head and sets length to 1 because we are already
counting the first node.

--------------------------------------------------------------------------------

Line: while (tail.next != null) { tail = tail.next; length++; }
What it does:
Walks forward node by node until tail reaches the last node in the list,
incrementing length for every step taken so we know the total number of nodes.

--------------------------------------------------------------------------------

Line: k = k % length;
What it does:
Shrinks k using remainder division. Rotating a list of length 5 by 5 steps puts
every node back where it started, so k = 7 on a list of length 5 is the same as
rotating by 2 steps (7 % 5 = 2).

--------------------------------------------------------------------------------

Line: if (k == 0) { return head; }
What it does:
If k is an exact multiple of length (for example, k = 10 and length = 5), then
k % length becomes 0, meaning no net shift is needed, so we return head early.

--------------------------------------------------------------------------------

Line: tail.next = head;
What it does:
Links the end of the list back to the start, turning the straight chain of
nodes into a continuous circular loop.

--------------------------------------------------------------------------------

Line: int stepsToNewTail = length - k;
What it does:
Calculates the 1-based position of the new tail from the original head. If
length is 5 and k is 2, the last 2 nodes move to the front, leaving 3 nodes in
the first part—so the 3rd node becomes the new tail.

--------------------------------------------------------------------------------

Line: ListNode newTail = head; for (int i = 1; i < stepsToNewTail; i++) { newTail = newTail.next; }
What it does:
Starts newTail at head and steps forward until it lands on the node at position
stepsToNewTail. With stepsToNewTail = 3, the loop runs for i = 1 and i = 2
(two pointer jumps), landing on the 3rd node.

--------------------------------------------------------------------------------

Line: ListNode newHead = newTail.next;
What it does:
Saves the node immediately after newTail as newHead because that node will be the
first node of our rotated list.

--------------------------------------------------------------------------------

Line: newTail.next = null;
What it does:
Cuts the circular link after newTail so the new end of the list properly points
to null instead of looping forever.

--------------------------------------------------------------------------------

Line: return newHead;
What it does:
Returns newHead as the entry point to the newly rotated linked list.


================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Input:
head = [1] -> [2] -> [3] -> [4] -> [5] -> null
k = 2
Expected Output:
[4] -> [5] -> [1] -> [2] -> [3] -> null


Step 1: Base Case Check
- Tested: head == null (false), head.next == null (false), k == 0 (false).
- Action: None skipped; proceed to measure the list.
- Current list: [1] -> [2] -> [3] -> [4] -> [5] -> null


Step 2: Find Tail and Length
- Initialized: tail = [1], length = 1.
- Iteration 1: tail.next is [2] (not null) -> tail moves to [2], length becomes 2.
- Iteration 2: tail.next is [3] (not null) -> tail moves to [3], length becomes 3.
- Iteration 3: tail.next is [4] (not null) -> tail moves to [4], length becomes 4.
- Iteration 4: tail.next is [5] (not null) -> tail moves to [5], length becomes 5.
- Loop ends because tail.next is null.
- Result: tail = [5], length = 5.


Step 3: Normalize k with Modulo
- Tested / Computed: k = 2 % 5 = 2.
- Check: k == 0 is false (2 != 0), so we still need to rotate by 2.


Step 4: Form a Circular Linked List
- Added link: tail.next = head -> node [5] now points to node [1].
- Visual list:

  +-----------------------------------+
  v                                   |
  [1] ---> [2] ---> [3] ---> [4] ---> [5]
  (head)                              (tail)


Step 5: Locate newTail
- Computed: stepsToNewTail = length - k = 5 - 2 = 3.
- Initialized: newTail = [1] (1st node).
- Loop runs for i = 1 and i = 2 (stops before i = 3):
  - i = 1: newTail moves from [1] to [2] (2nd node).
  - i = 2: newTail moves from [2] to [3] (3rd node).
- Result: newTail = [3].


Step 6: Assign newHead and Delete (Break) the Link Between [3] and [4]
- Added reference: newHead = newTail.next -> newHead points to [4].
- Deleted link: newTail.next = null -> the pointer from [3] to [4] is severed
  and replaced with null.

  Before deleting link [3] -> [4]:
  ... ---> [3] ---> [4] ---> [5] ---> [1] ---> [2] ---> [3] ...
            ^        ^
         newTail  newHead

  Action taken on link [3].next:
  [3] ---X [4]   (link to [4] removed)
  [3] ---> null  (new null terminator added)

  List after breaking the circle:
  newHead -> [4] ---> [5] ---> [1] ---> [2] ---> [3] ---> null
                                                  ^
                                               newTail


Step 7: Return newHead
- Returned: node [4], which starts the rotated list [4] -> [5] -> [1] -> [2] -> [3] -> null.


================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Time Complexity: O(n)
- n is the total number of nodes in the linked list.
- Why it is O(n): We walk through the list once to find the tail and count n
  nodes, and then walk at most n steps again to find newTail. Even combined,
  that is at most about 2 * n steps, which simplifies to O(n) in Big-O.

Space Complexity: O(1)
- Why it is O(1): We only create a few single-node pointer variables (tail,
  newTail, newHead) and integer counters (length, k, stepsToNewTail, i). No
  extra arrays, lists, or new nodes are allocated.


================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why do we use k = k % length instead of rotating k times one node at a time?
Spoken Answer:
"If k is huge—like 1,000,000,000—rotating one node at a time would time out
or take O(n * k) time. Since rotating by the full length of the list brings
every node back to its original spot, k % length gives us the exact same final
list in a single division, keeping the runtime at O(n)."

Q2: What happens if k is larger than the length of the list, or equal to a
multiple of the length?
Spoken Answer:
"k % length handles both cleanly. If k is greater than length, say k = 7 and
length = 5, 7 % 5 gives 2, so we only rotate by 2. If k is an exact multiple
like 5 or 10, k % 5 becomes 0, and our if (k == 0) check returns head right
away without touching any pointers."

Q3: Which edge cases should we double-check on a linked list rotation problem?
Spoken Answer:
"The main ones are an empty list (head == null), a single-node list
(head.next == null), k == 0, and k being a multiple of the list length.
Checking those upfront prevents null pointer errors and avoids unnecessary work."
================================================================================
*/
