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

EXAMPLE INPUT
-------------
Original list (3 nodes):
  Node A (val = 7)  -> Node B (val = 13) -> Node C (val = 11) -> null

Random pointers in original list:
  A.random -> null
  B.random -> A
  C.random -> B

Notation in trace below:
  - Original nodes: A(7), B(13), C(11)
  - Cloned nodes:   A'(7), B'(13), C'(11)
  - Nothing is deleted in this algorithm; entries are added to Map `m` and
    pointers are assigned.

INITIALIZATION (Before loops)
-----------------------------
- Added to Map `m`: `A -> A'`
- Tested: `head == null` -> false
- Current state:
  Map `m`: { A: A' }
  Original chain: A(7) -> B(13) -> C(11) -> null
  Cloned chain:   A'(7)  [oldTemp = B(13), newTemp = A'(7)]

PASS 1 - STEP 1 (`oldTemp` = B(13))
------------------------------------
- Tested: `oldTemp != null` -> true (at B(13))
- Added:
  - Created `B'(13)`
  - Added to Map `m`: `B -> B'`
  - Linked `A'.next = B'(13)`
  - Moved `oldTemp` from `B(13)` to `C(11)`
  - Moved `newTemp` from `A'(7)` to `B'(13)`
- Current state:
  Map `m`: { A: A', B: B' }
  Cloned chain: A'(7) -> B'(13)  [oldTemp = C(11), newTemp = B'(13)]

PASS 1 - STEP 2 (`oldTemp` = C(11))
------------------------------------
- Tested: `oldTemp != null` -> true (at C(11))
- Added:
  - Created `C'(11)`
  - Added to Map `m`: `C -> C'`
  - Linked `B'.next = C'(11)`
  - Moved `oldTemp` from `C(11)` to `null`
  - Moved `newTemp` from `B'(13)` to `C'(11)`
- Current state:
  Map `m`: { A: A', B: B', C: C' }
  Cloned chain: A'(7) -> B'(13) -> C'(11) -> null  [oldTemp = null, newTemp = C'(11)]

PASS 1 - EXIT
-------------
- Tested: `oldTemp != null` -> false (`oldTemp` is `null`)
- Reset pointers for Pass 2: `oldTemp = A(7)`, `newTemp = A'(7)`

PASS 2 - STEP 1 (`oldTemp` = A(7), `newTemp` = A'(7))
-----------------------------------------------------
- Tested: `oldTemp != null` -> true (at A(7))
- Looked up `m.get(A.random)` -> `m.get(null)` -> `null`
- Added / assigned: `A'.random = null`
- Moved `oldTemp` to `B(13)`, `newTemp` to `B'(13)`
- Current state:
  A'(7).random -> null

PASS 2 - STEP 2 (`oldTemp` = B(13), `newTemp` = B'(13))
------------------------------------------------------
- Tested: `oldTemp != null` -> true (at B(13))
- Looked up `m.get(B.random)` -> `m.get(A)` -> `A'(7)`
- Added / assigned: `B'.random = A'(7)`
- Moved `oldTemp` to `C(11)`, `newTemp` to `C'(11)`
- Current state:
  A'(7).random -> null
  B'(13).random -> A'(7)

PASS 2 - STEP 3 (`oldTemp` = C(11), `newTemp` = C'(11))
------------------------------------------------------
- Tested: `oldTemp != null` -> true (at C(11))
- Looked up `m.get(C.random)` -> `m.get(B)` -> `B'(13)`
- Added / assigned: `C'.random = B'(13)`
- Moved `oldTemp` to `null`, `newTemp` to `null`
- Current state:
  A'(7)  -> B'(13) -> C'(11) -> null
  (null)     (A')     (B')    [random pointers]

PASS 2 - EXIT & RETURN
----------------------
- Tested: `oldTemp != null` -> false (`oldTemp` is `null`)
- Returns `newHead`, which points to `A'(7)`.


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
     its original node (`A -> A' -> B -> B' -> C -> C'`). Then in one pass,
     `A'.random = A.random.next` (if `A.random` is not null). Finally, we
     unweave the two lists so the original list is restored and we return the
     cloned head. That brings extra space down to `O(1)` while keeping time at
     `O(n)`."

2. **Why can't we just copy the list in a single pass without a HashMap?**
   - **Spoken Answer:** "Because a node's `random` pointer can point forward to a
     node we haven't created yet. If we try to wire `random` immediately on the
     first pass, that target node might not exist yet. Storing `original -> copy`
     mappings first guarantees every target node already exists when we assign
     `random` pointers."

3. **What edge cases should we check on this solution?**
   - **Spoken Answer:** "First, an empty list (`head == null`), which returns
     `null` right away. Second, a single node whose `random` points to itself or
     to `null`. Third, a list where multiple nodes have `random` pointing to the
     same node or `null`—which our `HashMap` handles cleanly because `m.get(null)`
     returns `null`."
================================================================================
*/
