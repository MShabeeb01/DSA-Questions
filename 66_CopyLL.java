import java.util.HashMap;
import java.util.Map;

class Solution {
    // Deep copy a linked list with next and random pointers using a HashMap
    public Node copyRandomList(Node head) {
        // Handle empty list edge case
        if (head == null) {
            return null;
        }

        // Map original node -> copied node
        Map<Node, Node> m = new HashMap<>();

        // Create head copy and initialize traversal pointers
        Node newHead = new Node(head.val);
        Node oldTemp = head.next;
        Node newTemp = newHead;
        m.put(head, newHead);

        // Pass 1: create all copied nodes, link next pointers, and save map entries
        while (oldTemp != null) {
            Node copyNode = new Node(oldTemp.val);
            m.put(oldTemp, copyNode);
            newTemp.next = copyNode;

            oldTemp = oldTemp.next;
            newTemp = newTemp.next;
        }

        // Pass 2: wire random pointers on copied nodes using the map
        oldTemp = head;
        newTemp = newHead;

        while (oldTemp != null) {
            newTemp.random = m.get(oldTemp.random);
            oldTemp = oldTemp.next;
            newTemp = newTemp.next;
        }

        // Return head of the newly created deep copy
        return newHead;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

SUMMARY OF THE APPROACH
-----------------------
Each node in this linked list has a normal `next` pointer and a `random` pointer
that can point to any node in the list or `null`. If you try to copy the list in
one pass, a node's `random` target might not exist yet in the new list.

To solve this cleanly, we use a two-pass approach with a `HashMap` (`Map<Node, Node>`)
and two moving pointers (`oldTemp` and `newTemp`):
1. Pass 1 (Clone nodes & `next` links): Walk through the original list, create a
   new copy for every node, link the copied `next` pointers, and store
   `originalNode -> copiedNode` in the `HashMap`.
2. Pass 2 (Connect `random` links): Walk both lists again from the start. For
   each original node, look up `m.get(oldTemp.random)` to find the exact copied
   target node and attach it to `newTemp.random`.

LINE-BY-LINE EXPLANATION
------------------------

Line: `if (head == null) { return null; }`
What it does: Checks if the input list is empty. If `head` is `null`, there is
nothing to copy, so it immediately returns `null`.
--------------------------------------------------------------------------------

Line: `Map<Node, Node> m = new HashMap<>();`
What it does: Creates an empty lookup table (`m`) that pairs each original node
with its brand-new cloned node.
--------------------------------------------------------------------------------

Line: `Node newHead = new Node(head.val);`
What it does: Creates the first node of the copied list using the value from
`head` and saves its reference in `newHead` so we do not lose the start of the
new list.
--------------------------------------------------------------------------------

Line: `Node oldTemp = head.next; Node newTemp = newHead; m.put(head, newHead);`
What it does: Sets `oldTemp` to the second node in the original list, sets
`newTemp` to the newly created head of the copied list, and records the
`head -> newHead` pair in the map.
--------------------------------------------------------------------------------

Block: `while (oldTemp != null) { ... }` (Pass 1)
What it does: Loops through the remaining nodes of the original list one by one.
Inside each step, it makes a new node (`copyNode`), saves `oldTemp -> copyNode` in
`m`, links `newTemp.next = copyNode`, and moves both `oldTemp` and `newTemp`
forward by one node.
--------------------------------------------------------------------------------

Line: `oldTemp = head; newTemp = newHead;`
What it does: Resets both pointers back to the beginning of their respective
lists before starting Pass 2.
--------------------------------------------------------------------------------

Block: `while (oldTemp != null) { newTemp.random = m.get(oldTemp.random); ... }` (Pass 2)
What it does: Walks both lists together from start to finish. For each node, it
looks up `oldTemp.random` in `m` to get the matching copied node (or `null` if
`oldTemp.random` is `null`), assigns it to `newTemp.random`, and advances both
pointers.
--------------------------------------------------------------------------------

Line: `return newHead;`
What it does: Returns `newHead`, the entry point to the completely independent
deep copy of the linked list.
--------------------------------------------------------------------------------


================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

EXAMPLE INPUT (LeetCode Example 1)
----------------------------------
Input: head = [[7,null],[13,0],[11,4],[10,2],[1,0]]

VISUAL DIAGRAM OF ORIGINAL LIST CONNECTIONS (`next` and `random`)
----------------------------------------------------------------
  next pointers:
    [7]  ------>  [13]  ------>  [11]  ------>  [10]  ------>  [1]  ------>  null
    idx 0          idx 1          idx 2          idx 3          idx 4

  random pointers:
    [7]   --->  null
    [13]  --->  [7]   (points back to idx 0)
    [11]  --->  [1]   (points forward to idx 4)
    [10]  --->  [11]  (points back to idx 2)
    [1]   --->  [7]   (points back to idx 0)

  Combined visual view:
         +--------------------------------------------------------+
         |                         +------------------------------+ |
         v                         v                              | |
    [7: idx 0] -----> [13: idx 1] -----> [11: idx 2] -----> [10: idx 3] -----> [1: idx 4] ---> null
     ^   |             |                    |   ^                  |
     |   +---(null)----+                    |   +------(random)----+
     +-----------(random)-------------------+
     +-----------(random)----------------------------------------+

Notation in trace below:
  - Original nodes: N0(7), N1(13), N2(11), N3(10), N4(1)
  - Cloned nodes:   C0(7), C1(13), C2(11), C3(10), C4(1)
  - Nothing is deleted in this algorithm; entries are added to Map `m` and
    pointers are assigned.

INITIALIZATION (Before loops)
-----------------------------
- Tested: `head == null` -> false (`head` is `N0(7)`)
- Added:
  - Created `C0(7)` (`newHead = C0(7)`)
  - Added to Map `m`: `N0(7) -> C0(7)`
  - Set `oldTemp = N1(13)`, `newTemp = C0(7)`
- Current state:
  Map `m` size: 1 | { N0: C0 }
  Cloned chain: [C0(7)]  [oldTemp = N1(13), newTemp = C0(7)]

PASS 1 - STEP 1 (`oldTemp` = N1(13))
------------------------------------
- Tested: `oldTemp != null` -> true (at `N1(13)`)
- Added:
  - Created `C1(13)`
  - Added to Map `m`: `N1(13) -> C1(13)`
  - Linked `C0(7).next = C1(13)`
  - Moved `oldTemp` to `N2(11)`, moved `newTemp` to `C1(13)`
- Current state:
  Map `m` size: 2 | { N0: C0, N1: C1 }
  Cloned chain: [C0(7)] ---> [C1(13)]  [oldTemp = N2(11), newTemp = C1(13)]

PASS 1 - STEP 2 (`oldTemp` = N2(11))
------------------------------------
- Tested: `oldTemp != null` -> true (at `N2(11)`)
- Added:
  - Created `C2(11)`
  - Added to Map `m`: `N2(11) -> C2(11)`
  - Linked `C1(13).next = C2(11)`
  - Moved `oldTemp` to `N3(10)`, moved `newTemp` to `C2(11)`
- Current state:
  Map `m` size: 3 | { N0: C0, N1: C1, N2: C2 }
  Cloned chain: [C0(7)] ---> [C1(13)] ---> [C2(11)]  [oldTemp = N3(10), newTemp = C2(11)]

PASS 1 - STEP 3 (`oldTemp` = N3(10))
------------------------------------
- Tested: `oldTemp != null` -> true (at `N3(10)`)
- Added:
  - Created `C3(10)`
  - Added to Map `m`: `N3(10) -> C3(10)`
  - Linked `C2(11).next = C3(10)`
  - Moved `oldTemp` to `N4(1)`, moved `newTemp` to `C3(10)`
- Current state:
  Map `m` size: 4 | { N0: C0, N1: C1, N2: C2, N3: C3 }
  Cloned chain: [C0(7)] ---> [C1(13)] ---> [C2(11)] ---> [C3(10)]  [oldTemp = N4(1), newTemp = C3(10)]

PASS 1 - STEP 4 (`oldTemp` = N4(1))
-----------------------------------
- Tested: `oldTemp != null` -> true (at `N4(1)`)
- Added:
  - Created `C4(1)`
  - Added to Map `m`: `N4(1) -> C4(1)`
  - Linked `C3(10).next = C4(1)`
  - Moved `oldTemp` to `null`, moved `newTemp` to `C4(1)`
- Current state:
  Map `m` size: 5 | { N0: C0, N1: C1, N2: C2, N3: C3, N4: C4 }
  Cloned chain: [C0(7)] ---> [C1(13)] ---> [C2(11)] ---> [C3(10)] ---> [C4(1)] ---> null
  [oldTemp = null, newTemp = C4(1)]

PASS 1 - EXIT
-------------
- Tested: `oldTemp != null` -> false (`oldTemp` is `null`)
- Reset pointers for Pass 2: `oldTemp = N0(7)`, `newTemp = C0(7)`

PASS 2 - STEP 1 (`oldTemp` = N0(7), `newTemp` = C0(7))
------------------------------------------------------
- Tested: `oldTemp != null` -> true (at `N0(7)`)
- Looked up `m.get(N0(7).random)` -> `m.get(null)` -> `null`
- Added / assigned: `C0(7).random = null`
- Moved `oldTemp` to `N1(13)`, `newTemp` to `C1(13)`
- Current state:
  C0(7).random -> null

PASS 2 - STEP 2 (`oldTemp` = N1(13), `newTemp` = C1(13))
--------------------------------------------------------
- Tested: `oldTemp != null` -> true (at `N1(13)`)
- Looked up `m.get(N1(13).random)` -> `m.get(N0(7))` -> `C0(7)`
- Added / assigned: `C1(13).random = C0(7)`
- Moved `oldTemp` to `N2(11)`, `newTemp` to `C2(11)`
- Current state:
  C0(7).random -> null
  C1(13).random -> C0(7)

PASS 2 - STEP 3 (`oldTemp` = N2(11), `newTemp` = C2(11))
--------------------------------------------------------
- Tested: `oldTemp != null` -> true (at `N2(11)`)
- Looked up `m.get(N2(11).random)` -> `m.get(N4(1))` -> `C4(1)`
- Added / assigned: `C2(11).random = C4(1)`
- Moved `oldTemp` to `N3(10)`, `newTemp` to `C3(10)`
- Current state:
  C0(7).random -> null
  C1(13).random -> C0(7)
  C2(11).random -> C4(1)

PASS 2 - STEP 4 (`oldTemp` = N3(10), `newTemp` = C3(10))
--------------------------------------------------------
- Tested: `oldTemp != null` -> true (at `N3(10)`)
- Looked up `m.get(N3(10).random)` -> `m.get(N2(11))` -> `C2(11)`
- Added / assigned: `C3(10).random = C2(11)`
- Moved `oldTemp` to `N4(1)`, `newTemp` to `C4(1)`
- Current state:
  C0(7).random -> null
  C1(13).random -> C0(7)
  C2(11).random -> C4(1)
  C3(10).random -> C2(11)

PASS 2 - STEP 5 (`oldTemp` = N4(1), `newTemp` = C4(1))
-------------------------------------------------------
- Tested: `oldTemp != null` -> true (at `N4(1)`)
- Looked up `m.get(N4(1).random)` -> `m.get(N0(7))` -> `C0(7)`
- Added / assigned: `C4(1).random = C0(7)`
- Moved `oldTemp` to `null`, `newTemp` to `null`
- Current state (final cloned list connections):
         +----------------------------------------------------------+
         |                           +------------------------------+ |
         v                           v                              | |
    [C0(7)] -----> [C1(13)] -----> [C2(11)] -----> [C3(10)] -----> [C4(1)] ---> null
     ^                |                 |   ^                  |
     |                +-----(null)------+   +------(random)----+
     +-------------(random)---------------+
     +-------------(random)----------------------------------------+

PASS 2 - EXIT & RETURN
----------------------
- Tested: `oldTemp != null` -> false (`oldTemp` is `null`)
- Returns `newHead` (`C0(7)`), representing `[[7,null],[13,0],[11,4],[10,2],[1,0]]`.


================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

- **Time Complexity: O(n)**
  - `n` = total number of nodes in the original linked list.
  - Why it is O(n): We walk through the list twice—once in Pass 1 to clone
    nodes and `next` pointers, and once in Pass 2 to assign `random` pointers.
    Each step does constant-time (`O(1)`) work and `HashMap` lookup/insert, so
    two linear passes still take `O(n)` time.

- **Space Complexity: O(n)**
  - `n` = total number of nodes in the original linked list.
  - Why it is O(n): The `HashMap` stores one entry (`original -> copy`) for
    every node in the list, which grows linearly with `n` (ignoring the output
    list itself, which is required by the problem).


================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. **Can you do this with O(1) extra space instead of using a HashMap?**
   - **Spoken Answer:** "Yes. We can interleave each cloned node right after
     its original node (`N0 -> C0 -> N1 -> C1 -> ...`). Then in one pass,
     `C.random = N.random.next` (when `N.random` is not null). Finally, we
     separate the two lists so the original list is restored and we return
     `newHead`. That reduces extra space to `O(1)` while keeping `O(n)` time."

2. **Why can't we just copy the list in a single pass without a HashMap?**
   - **Spoken Answer:** "Because a node's `random` pointer can point forward to a
     node we haven't created yet—like `N2(11)` pointing to `N4(1)` in Example 1.
     If we try to wire `random` immediately on the first pass, `C4(1)` might not
     exist yet. Storing `original -> copy` mappings first guarantees every target
     node already exists when we assign `random` pointers."

3. **What edge cases should we check on this solution?**
   - **Spoken Answer:** "First, an empty list (`head == null`), which returns
     `null` right away. Second, a single node whose `random` points to itself or
     to `null`. Third, a list where multiple nodes have `random` pointing to the
     same node or `null`—like `N1(13)` and `N4(1)` both pointing to index `0` in
     Example 1, which works cleanly with `m.get(...)`."
================================================================================
*/
