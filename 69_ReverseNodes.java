class Solution {
    // Reverse nodes of a linked list in groups of size k (LeetCode 25)
    public ListNode reverseKGroup(ListNode head, int k) {
        // Quick exit for empty list or group size of 1 or less
        if (head == null || k <= 1) {
            return head;
        }

        // Dummy node before head simplifies reconnecting the first reversed group
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Points to the node right before the current k-group
        ListNode groupPrev = dummy;

        while (true) {
            // Check if at least k nodes remain in the current group
            ListNode kthNode = getKthNode(groupPrev, k);
            if (kthNode == null) {
                break;
            }

            // Save boundaries around the current k-group
            ListNode groupNext = kthNode.next;
            ListNode curr = groupPrev.next;
            ListNode prev = groupNext;

            // Reverse the k nodes in place
            while (curr != groupNext) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            // Reconnect previous group to new head and advance groupPrev to current tail
            ListNode temp = groupPrev.next;
            groupPrev.next = kthNode;
            groupPrev = temp;
        }

        return dummy.next;
    }

    // Walk k steps forward from start; return null if fewer than k nodes exist
    private ListNode getKthNode(ListNode start, int k) {
        while (start != null && k > 0) {
            start = start.next;
            k--;
        }
        return start;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

SUMMARY OF THE APPROACH:
We process the linked list in chunks of size k using pointers and a dummy
anchor node.

For each chunk, we first look ahead k steps to make sure a full group of k
nodes exists. If fewer than k nodes are left, we stop so leftover nodes stay in
their original order. When a full group is available, we reverse the links
inside that group in place so its tail connects directly to the start of the
next group (groupNext), then attach the previous group's tail to the newly
reversed head (kthNode), and move our anchor pointer forward to the end of the
just-reversed group.


LINE-BY-LINE EXPLANATION:

Line: class Solution {
What it does:
Starts the class wrapper required by LeetCode for the solution method.

--------------------------------------------------------------------------------

Line: public ListNode reverseKGroup(ListNode head, int k) {
What it does:
Defines the main method taking the starting node (head) of a linked list and
group size k, and returning the head of the updated list.

--------------------------------------------------------------------------------

Line: if (head == null || k <= 1) { return head; }
What it does:
Handles trivial cases right away. If the list is empty or k is 1 or less, no
group reversal is needed, so we return head immediately.

--------------------------------------------------------------------------------

Line: ListNode dummy = new ListNode(0); dummy.next = head;
What it does:
Creates a fake starting node (dummy) pointing to head so we do not need special
logic when the first node of the list changes after reversing the first group.

--------------------------------------------------------------------------------

Line: ListNode groupPrev = dummy;
What it does:
Initializes groupPrev right before the first group so we always have a handle to
the node just before the chunk we are reversing.

--------------------------------------------------------------------------------

Line: while (true) {
What it does:
Starts a loop that processes one k-sized group at a time until fewer than k
nodes remain (at which point we break out).

--------------------------------------------------------------------------------

Line: ListNode kthNode = getKthNode(groupPrev, k);
What it does:
Calls the helper method to find the k-th node starting from groupPrev (which is
the last node of the current k-group).

--------------------------------------------------------------------------------

Line: if (kthNode == null) { break; }
What it does:
Checks if there were fewer than k nodes left in the list. If kthNode is null,
we exit the loop and leave the remaining nodes untouched.

--------------------------------------------------------------------------------

Line: ListNode groupNext = kthNode.next;
What it does:
Saves the node immediately after the current k-group so we know where the next
group begins and where the reversed group's tail should point.

--------------------------------------------------------------------------------

Line: ListNode curr = groupPrev.next; ListNode prev = groupNext;
What it does:
Sets curr to the first node of the current group and sets prev to groupNext.
Starting prev at groupNext means the first reversed node (which becomes the
group's tail) automatically links to groupNext.

--------------------------------------------------------------------------------

Line: while (curr != groupNext) {
What it does:
Loops through every node in the current k-group until curr reaches groupNext.

--------------------------------------------------------------------------------

Line: ListNode temp = curr.next; curr.next = prev; prev = curr; curr = temp;
What it does:
Flips one pointer at a time: saves the next node in temp, points curr.next
backward to prev, advances prev to curr, and moves curr forward to temp.

--------------------------------------------------------------------------------

Line: ListNode temp = groupPrev.next;
What it does:
Saves the original first node of the current group in temp. After reversal,
this node is now the last node (tail) of the reversed group.

--------------------------------------------------------------------------------

Line: groupPrev.next = kthNode;
What it does:
Connects the node before the group (groupPrev) to kthNode, which is now the
new first node (head) of the reversed group.

--------------------------------------------------------------------------------

Line: groupPrev = temp;
What it does:
Moves groupPrev forward to temp (the tail of the current reversed group) so it
is ready right before the next group in the next iteration.

--------------------------------------------------------------------------------

Line: return dummy.next;
What it does:
Returns dummy.next as the final head of the linked list.

--------------------------------------------------------------------------------

Line: private ListNode getKthNode(ListNode start, int k) { while (start != null && k > 0) { start = start.next; k--; } return start; }
What it does:
Helper method that steps forward k times from start. If it hits null before k
reaches 0, there are fewer than k nodes left, so it returns null; otherwise it
returns the k-th node.


================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Input:
head = [1] -> [2] -> [3] -> [4] -> [5] -> null
k = 2
Expected Output:
[2] -> [1] -> [4] -> [3] -> [5] -> null


Setup:
- Checked base case: head != null and k = 2 (> 1).
- Created dummy(0) and set dummy.next = [1].
- Initialized groupPrev = dummy(0).
- Current list:
  [0(dummy)] -> [1] -> [2] -> [3] -> [4] -> [5] -> null


Iteration 1 (Group of 2 starting after dummy(0)):
- Tested group size: getKthNode(dummy(0), 2) -> steps to [1], then [2] -> kthNode = [2] (not null).
- Saved boundaries: groupNext = [3], curr = [1], prev = [3].
- Reversing nodes inside while (curr != [3]):
  - Pass 1 (curr = [1], prev = [3]):
    - temp = [2]
    - Removed old link [1] -> [2] and added link [1] -> [3] (prev)
    - prev = [1], curr = [2]
  - Pass 2 (curr = [2], prev = [1]):
    - temp = [3]
    - Removed old link [2] -> [3] and added link [2] -> [1] (prev)
    - prev = [2], curr = [3]
  - Loop ends because curr == groupNext ([3]).
- Reconnecting group 1:
  - temp = groupPrev.next -> [1] (now the tail of this reversed group).
  - Removed link dummy(0) -> [1] and added link dummy(0) -> [2] (kthNode).
  - Moved groupPrev to temp ([1]).
- List after Iteration 1:
  [0(dummy)] -> [2] -> [1] -> [3] -> [4] -> [5] -> null
                        ^
                     groupPrev


Iteration 2 (Group of 2 starting after groupPrev = [1]):
- Tested group size: getKthNode([1], 2) -> steps to [3], then [4] -> kthNode = [4] (not null).
- Saved boundaries: groupNext = [5], curr = [3], prev = [5].
- Reversing nodes inside while (curr != [5]):
  - Pass 1 (curr = [3], prev = [5]):
    - temp = [4]
    - Removed old link [3] -> [4] and added link [3] -> [5] (prev)
    - prev = [3], curr = [4]
  - Pass 2 (curr = [4], prev = [3]):
    - temp = [5]
    - Removed old link [4] -> [5] and added link [4] -> [3] (prev)
    - prev = [4], curr = [5]
  - Loop ends because curr == groupNext ([5]).
- Reconnecting group 2:
  - temp = groupPrev.next -> [3] (now the tail of this reversed group).
  - Removed link [1] -> [3] and added link [1] -> [4] (kthNode).
  - Moved groupPrev to temp ([3]).
- List after Iteration 2:
  [0(dummy)] -> [2] -> [1] -> [4] -> [3] -> [5] -> null
                                     ^
                                  groupPrev


Iteration 3 (Check remaining nodes after groupPrev = [3]):
- Tested group size: getKthNode([3], 2) -> step 1 moves to [5], step 2 moves to null -> kthNode = null.
- Action: Fewer than 2 nodes remain, so we break out of the while (true) loop.
- Leftover node [5] is not reversed or deleted; it stays right where it is:
  [0(dummy)] -> [2] -> [1] -> [4] -> [3] -> [5] -> null


Final Return:
- Returned dummy.next -> [2] -> [1] -> [4] -> [3] -> [5] -> null.


================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Time Complexity: O(n)
- n is the total number of nodes in the linked list.
- Why it is O(n): Each node is visited at most twice—once when getKthNode
  checks ahead for a group of size k, and once when reversing the links in
  that group (nodes in an incomplete trailing group are only visited by
  getKthNode). At most ~2 * n pointer steps happen overall, which simplifies to
  O(n).

Space Complexity: O(1)
- Why it is O(1): We only use a fixed number of pointer variables (dummy,
  groupPrev, kthNode, groupNext, curr, prev, temp) and loop counter k. No
  extra data structures or recursive call stacks are used.


================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why do we use a dummy node in front of head?
Spoken Answer:
"Reversing the first group changes which node is at the front of the list. A
dummy node gives us a fixed anchor before head, so reconnecting the first
group uses the exact same groupPrev.next = kthNode logic as every later group
without special-case code."

Q2: What happens if the total number of nodes is not a multiple of k?
Spoken Answer:
"Before reversing a group, getKthNode walks k steps forward. If it hits null
before finishing k steps, fewer than k nodes are left, so we break out of the
loop and leave those trailing nodes untouched in their original order."

Q3: How does this iterative O(1) space solution compare to a recursive one?
Spoken Answer:
"A recursive solution reverses one group of k and calls reverseKGroup on the
rest of the list, which is clean to write, but it uses O(n / k) call-stack
space. This iterative solution keeps space strictly at O(1) by wiring each
reversed group's tail straight to groupNext and advancing groupPrev."
================================================================================
*/
