class Solution {
    // Add two numbers stored in reverse order in singly-linked lists
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy anchor node avoids special head-handling code
        ListNode dummyHead = new ListNode(0);
        ListNode curr = dummyHead;
        int carry = 0;

        // Keep adding while either list has nodes or carry remains
        while (l1 != null || l2 != null || carry != 0) {
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            // Compute column sum, carry digit, and ones digit
            int sum = val1 + val2 + carry;
            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;

            // Move list pointers forward when not at the end
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        // Skip dummy node and return actual result head
        return dummyHead.next;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

SUMMARY OF THE APPROACH:
This solution mimics standard elementary school addition column by column from
right to left. Because the digits in the linked lists are already stored in
reverse order (smallest place value at the front), we can walk both lists from
the start, add two digits plus any carry from the previous step, save the ones
digit in a new node, and pass the tens digit forward as the new carry. A dummy
head node is used to build the answer list cleanly without special cases.

--------------------------------------------------------------------------------

LINE-BY-LINE EXPLANATION:

Line: class Solution {
What it does: Declares the Solution class required by LeetCode to hold the
method.

--------------------------------------------------------------------------------

Line: public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
What it does: Starts the main method taking two linked list heads, l1 and l2,
and returning the head of a new linked list representing their sum.

--------------------------------------------------------------------------------

Line: ListNode dummyHead = new ListNode(0);
What it does: Creates a placeholder node with value 0 so we always have a
starting anchor node to attach answer nodes onto.

--------------------------------------------------------------------------------

Line: ListNode curr = dummyHead;
What it does: Sets up a builder pointer curr starting at dummyHead so we can
append new result nodes at the end of the answer list.

--------------------------------------------------------------------------------

Line: int carry = 0;
What it does: Initializes carry to 0 to hold any overflow value (such as 1
when two digits add up to 10 or more) for the next column.

--------------------------------------------------------------------------------

Line: while (l1 != null || l2 != null || carry != 0) {
What it does: Keeps the loop running as long as l1 still has nodes, l2 still
has nodes, or carry is non-zero (for example, when 99 + 1 needs a final 1
node at the end).

--------------------------------------------------------------------------------

Line: int val1 = (l1 != null) ? l1.val : 0;
What it does: Reads l1.val if l1 is not null; otherwise uses 0 so a shorter
list is padded with zeros on the missing higher places.

--------------------------------------------------------------------------------

Line: int val2 = (l2 != null) ? l2.val : 0;
What it does: Reads l2.val if l2 is not null; otherwise uses 0 so a shorter
list is treated as having 0s in its remaining places.

--------------------------------------------------------------------------------

Line: int sum = val1 + val2 + carry;
What it does: Adds the current digit from l1, the current digit from l2, and
the incoming carry from the prior step.

--------------------------------------------------------------------------------

Line: carry = sum / 10;
What it does: Uses integer division by 10 to extract the carried-over digit
(for example, 10 / 10 gives 1, while 7 / 10 gives 0).

--------------------------------------------------------------------------------

Line: curr.next = new ListNode(sum % 10);
What it does: Uses remainder modulo 10 to get the single digit for this place
value (for example, 10 % 10 gives 0, while 7 % 10 gives 7) and attaches a new
node to the result list.

--------------------------------------------------------------------------------

Line: curr = curr.next;
What it does: Moves curr forward onto the newly created node so the next digit
will be attached after it.

--------------------------------------------------------------------------------

Line: if (l1 != null) l1 = l1.next;
What it does: Advances l1 to its next node if we have not reached the end of
l1 yet.

--------------------------------------------------------------------------------

Line: if (l2 != null) l2 = l2.next;
What it does: Advances l2 to its next node if we have not reached the end of
l2 yet.

--------------------------------------------------------------------------------

Line: return dummyHead.next;
What it does: Returns dummyHead.next, which is the real first node of the
result list (skipping the dummy 0 node).

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Input:
l1: [2] -> [4] -> [3]   (represents 342)
l2: [5] -> [6] -> [4]   (represents 465)
Expected Output:
[7] -> [0] -> [8]       (represents 807)

Note on list updates in this problem:
We do not delete nodes from l1 or l2. Each iteration adds one new node onto
the end of the result list and moves pointers forward.

---
INITIALIZATION:
- Created: dummyHead(0) -> null, curr points to dummyHead(0), carry = 0.
- Tested: Nothing tested yet before the first while check.
- Added / deleted: Added dummyHead(0); nothing deleted.

Visual state before loop:
  Result list: dummyHead(0) -> null
                 ^
               curr
  l1: [2] -> [4] -> [3] -> null
  l2: [5] -> [6] -> [4] -> null

---
ITERATION 1:
- Tested: l1 is not null, l2 is not null, carry is 0 -> loop condition is true.
- Computed: val1 = 2, val2 = 5, carry = 0 -> sum = 7.
  New carry = 7 / 10 = 0. New node value = 7 % 10 = 7.
- Added: Appended new node 7 to result list; curr moves to node 7; l1 moves to
  node 4; l2 moves to node 6.
- Deleted: None.

Visual state after Iteration 1:
  Result list: dummyHead(0) -> [7] -> null
                                ^
                              curr
  l1: [4] -> [3] -> null
  l2: [6] -> [4] -> null

---
ITERATION 2:
- Tested: l1 is not null, l2 is not null, carry is 0 -> loop condition is true.
- Computed: val1 = 4, val2 = 6, carry = 0 -> sum = 10.
  New carry = 10 / 10 = 1. New node value = 10 % 10 = 0.
- Added: Appended new node 0 to result list; curr moves to node 0; l1 moves to
  node 3; l2 moves to node 4.
- Deleted: None.

Visual state after Iteration 2:
  Result list: dummyHead(0) -> [7] -> [0] -> null
                                       ^
                                     curr
  l1: [3] -> null
  l2: [4] -> null

---
ITERATION 3:
- Tested: l1 is not null, l2 is not null, carry is 1 -> loop condition is true.
- Computed: val1 = 3, val2 = 4, carry = 1 -> sum = 8.
  New carry = 8 / 10 = 0. New node value = 8 % 10 = 8.
- Added: Appended new node 8 to result list; curr moves to node 8; l1 moves to
  null; l2 moves to null.
- Deleted: None.

Visual state after Iteration 3:
  Result list: dummyHead(0) -> [7] -> [0] -> [8] -> null
                                             ^
                                           curr
  l1: null
  l2: null

---
LOOP TERMINATION CHECK:
- Tested: l1 is null, l2 is null, and carry is 0 -> loop condition is false.
  Loop exits.
- Added / deleted: Nothing added or deleted.

Final returned list (dummyHead.next):
  [7] -> [0] -> [8] -> null

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

TIME COMPLEXITY: O(max(m, n))
- What m and n are: m is the number of nodes in l1, and n is the number of
  nodes in l2.
- Why it is O(max(m, n)): The while loop runs once for each digit position up
  to the length of the longer list (plus at most one extra step if a final
  carry remains). Each step does constant-time work.

SPACE COMPLEXITY: O(max(m, n))
- What m and n are: m is the number of nodes in l1, and n is the number of
  nodes in l2.
- Why it is O(max(m, n)): We build a new linked list to hold the sum, which
  has at most max(m, n) + 1 nodes. Extra pointer and integer variables take
  constant space.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. Question: Why is keeping carry != 0 in the while condition so important?
   Spoken Answer: "If the last two digits add up to 10 or more, there is a
   leftover carry of 1 after both lists hit null. Checking carry != 0 makes
   sure we create that extra node at the end instead of dropping the carry."

2. Question: What edge cases should you test for this problem?
   Spoken Answer: "I would check lists of different lengths like 99 + 1, a
   final carry creating a new node like 5 + 5, single-digit zeros like [0] and
   [0], and larger sums that produce multiple carries in a row."

3. Question: How would the approach change if the digits were stored in
   forward order instead of reverse order?
   Spoken Answer: "In forward order, the most significant digit comes first, so
   carries flow backward from right to left. I would either reverse both input
   lists first and reverse the result, or push digits onto two stacks so I can
   pop and add from the least significant digit first."
*/
