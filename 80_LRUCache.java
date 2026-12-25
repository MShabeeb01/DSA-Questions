class LRUCache {
    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>(); // Fast O(1) key -> node lookup
    private final Node head = new Node(-1, -1); // Dummy head (MRU side)
    private final Node tail = new Node(-1, -1); // Dummy tail (LRU side)

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail; // Link dummy head to dummy tail
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1; // Cache miss
        }
        removeNode(node); // Detach from current spot
        insertAfterHead(node); // Mark as most recently used
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value; // Update existing value
            removeNode(node);
            insertAfterHead(node); // Move to MRU position
            return;
        }

        if (map.size() == capacity) {
            Node lru = tail.prev; // Least recently used node
            removeNode(lru); // Delete from DLL
            map.remove(lru.key); // Delete from map
        }

        Node newNode = new Node(key, value);
        map.put(key, newNode); // Register in map
        insertAfterHead(newNode); // Insert at MRU position
    }

    private void insertAfterHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Problem Noted:
146. LRU Cache (Design an LRU Cache) — Design a cache with fixed capacity
supporting `get(key)` and `put(key, value)` in O(1) time, evicting the least
recently used entry when full.

Summary of the Approach:
We combine a HashMap with a Doubly Linked List (DLL) using dummy `head` and
`tail` nodes. The HashMap gives O(1) lookup from `key` to `Node`, while the
DLL keeps recency order: nodes right after `head` are Most Recently Used
(MRU), and nodes right before `tail` are Least Recently Used (LRU). Every
`get` or existing `put` promotes the node to the front; a full `put` evicts
the node right before `tail`.

=== [Class & Fields] ===

Line: class LRUCache {
What it does: Declares the LeetCode cache class (`LRUCache`).

--------------------------------------------------------------------------------

Line: private static class Node { int key; int value; Node prev; Node next; ... }
What it does: Defines each doubly linked list node holding its key, value,
previous-node pointer, and next-node pointer.

--------------------------------------------------------------------------------

Line: private final int capacity;
What it does: Stores the maximum number of key-value pairs the cache can hold.

--------------------------------------------------------------------------------

Line: private final Map<Integer, Node> map = new HashMap<>();
What it does: Maps each key to its Node for O(1) lookup, update, and removal.

--------------------------------------------------------------------------------

Line: private final Node head = new Node(-1, -1);
What it does: Creates a dummy front sentinel node (MRU boundary) so
insertions/removals never hit null checks.

--------------------------------------------------------------------------------

Line: private final Node tail = new Node(-1, -1);
What it does: Creates a dummy back sentinel node (LRU boundary) so evictions
never hit null checks.

=== [Function: LRUCache(int capacity)] ===

Line: this.capacity = capacity;
What it does: Saves the requested cache capacity into the instance field.

--------------------------------------------------------------------------------

Line: head.next = tail;
What it does: Points `head`'s forward link straight to `tail` to represent an
empty list.

--------------------------------------------------------------------------------

Line: tail.prev = head;
What it does: Points `tail`'s backward link straight to `head` to complete the
empty doubly linked list.

=== [Function: get(int key)] ===

Line: Node node = map.get(key);
What it does: Looks up `key` in the HashMap and grabs its Node reference.

--------------------------------------------------------------------------------

Line: if (node == null) { return -1; }
What it does: Cache miss—returns -1 immediately because the key is not stored.

--------------------------------------------------------------------------------

Line: removeNode(node);
What it does: Unlinks `node` from its current position in the doubly linked list.

--------------------------------------------------------------------------------

Line: insertAfterHead(node);
What it does: Re-attaches `node` right after `head` so it becomes the most
recently used (MRU) entry.

--------------------------------------------------------------------------------

Line: return node.value;
What it does: Returns the stored value for the requested key.

=== [Function: put(int key, int value)] ===

Line: Node node = map.get(key);
What it does: Checks whether `key` already exists in the cache.

--------------------------------------------------------------------------------

Line: if (node != null) { ... return; }
What it does: Existing-key path—updates `node.value`, detaches `node`, moves
it to MRU right after `head`, and exits early.

--------------------------------------------------------------------------------

Line: if (map.size() == capacity) { ... }
What it does: Cache-full check—if at capacity, grabs `Node lru = tail.prev`,
removes it from the DLL, and deletes `lru.key` from the HashMap.

--------------------------------------------------------------------------------

Line: Node newNode = new Node(key, value);
What it does: Allocates a new DLL node for the incoming key-value pair.

--------------------------------------------------------------------------------

Line: map.put(key, newNode);
What it does: Registers the new key and its node in the HashMap.

--------------------------------------------------------------------------------

Line: insertAfterHead(newNode);
What it does: Places the new node at the MRU front right after `head`.

=== [Function: insertAfterHead(Node node)] ===

Line: node.next = head.next;
What it does: Connects `node`'s forward pointer to whatever real node (or
`tail`) was previously right after `head`.

--------------------------------------------------------------------------------

Line: node.prev = head;
What it does: Connects `node`'s backward pointer to `head`.

--------------------------------------------------------------------------------

Line: head.next.prev = node;
What it does: Updates the old first node's (or `tail`'s) backward pointer to
point back to `node` instead of `head`.

--------------------------------------------------------------------------------

Line: head.next = node;
What it does: Updates `head`'s forward pointer to point to `node`, finishing
the splice.

=== [Function: removeNode(Node node)] ===

Line: node.prev.next = node.next;
What it does: Bypasses `node` going forward by linking its left neighbor directly
to its right neighbor.

--------------------------------------------------------------------------------

Line: node.next.prev = node.prev;
What it does: Bypasses `node` going backward by linking its right neighbor
directly to its left neighbor.

--------------------------------------------------------------------------------

Line: node.prev = null;
What it does: Clears `node`'s `prev` reference so it no longer points into the
list.

--------------------------------------------------------------------------------

Line: node.next = null;
What it does: Clears `node`'s `next` reference so `node` is fully detached.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example: capacity = 2
Operations: put(1,1), put(2,2), get(1), put(3,3)

Box Legend (every node has 3 slots):
  +------+--------+------+
  | prev | (k, v) | next |
  +------+--------+------+
  - `next` arrows point RIGHT (-->)
  - `prev` arrows point LEFT  (<--)
  - `H` = dummy HEAD (-1,-1), `T` = dummy TAIL (-1,-1)

--- Initial State (after constructor) ---
  Map: {}
  +------+---------+------+        +------+---------+------+
  | null | H(-1,-1)|  T   |  --->  |  H   | T(-1,-1)| null |
  |      |         |      |  <---  |      |         |      |
  +------+---------+------+        +------+---------+------+

--- Step 1: put(1, 1) ---
  * Action: Key 1 not in map, size 0 < 2. Create N1(1,1), insertAfterHead(N1).
  * Pointer wiring in insertAfterHead(N1):
      N1.next = H.next (T)
      N1.prev = H
      H.next.prev (T.prev) = N1
      H.next = N1
  * Map: { 1 -> N1 }
  +------+---------+------+        +------+--------+------+        +------+---------+------+
  | null | H(-1,-1)|  N1  |  --->  |  H   | (1,1)  |  T   |  --->  |  N1  | T(-1,-1)| null |
  |      |         |      |  <---  |      |        |      |  <---  |      |         |      |
  +------+---------+------+        +------+--------+------+        +------+---------+------+

--- Step 2: put(2, 2) ---
  * Action: Key 2 not in map, size 1 < 2. Create N2(2,2), insertAfterHead(N2).
  * Pointer wiring in insertAfterHead(N2):
      N2.next = H.next (N1)
      N2.prev = H
      N1.prev = N2
      H.next = N2
  * Map: { 1 -> N1, 2 -> N2 }
  +------+---------+------+   +------+--------+------+   +------+--------+------+   +------+---------+------+
  | null | H(-1,-1)|  N2  |-->|  H   | (2,2)  |  N1  |-->|  N2  | (1,1)  |  T   |-->|  N1  | T(-1,-1)| null |
  |      |         |      |<--|      |        |      |<--|      |        |      |<--|      |         |      |
  +------+---------+------+   +------+--------+------+   +------+--------+------+   +------+---------+------+
  (MRU is N2, LRU is N1)

--- Step 3: get(1) ---
  * Action: Key 1 found -> returns 1. Move N1 to MRU (after H).
  * 3a) removeNode(N1):
        N2.next = T
        T.prev  = N2
        N1.prev = null, N1.next = null   [N1 detached]
  * 3b) insertAfterHead(N1):
        N1.next = N2
        N1.prev = H
        N2.prev = N1
        H.next  = N1
  * Map: { 1 -> N1, 2 -> N2 }
  +------+---------+------+   +------+--------+------+   +------+--------+------+   +------+---------+------+
  | null | H(-1,-1)|  N1  |-->|  H   | (1,1)  |  N2  |-->|  N1  | (2,2)  |  T   |-->|  N2  | T(-1,-1)| null |
  |      |         |      |<--|      |        |      |<--|      |        |      |<--|      |         |      |
  +------+---------+------+   +------+--------+------+   +------+--------+------+   +------+---------+------+
  (MRU is now N1, LRU is now N2)

--- Step 4: put(3, 3) ---
  * Action: Key 3 not in map, size 2 == capacity -> EVICT LRU (T.prev = N2).
  * 4a) removeNode(N2) + map.remove(2):
        H.next = T, T.prev = H, N2.prev = null, N2.next = null
        [DELETED BOX]  +------+--------+------+
                       | null | (2,2)  | null |   (removed from Map)
                       +------+--------+------+
  * 4b) insertAfterHead(N3(3,3)) + map.put(3, N3):
        N3.next = N1, N3.prev = H, N1.prev = N3, H.next = N3
  * Map: { 1 -> N1, 3 -> N3 }
  +------+---------+------+   +------+--------+------+   +------+--------+------+   +------+---------+------+
  | null | H(-1,-1)|  N3  |-->|  H   | (3,3)  |  N1  |-->|  N3  | (1,1)  |  T   |-->|  N1  | T(-1,-1)| null |
  |      |         |      |<--|      |        |      |<--|      |        |      |<--|      |         |      |
  +------+---------+------+   +------+--------+------+   +------+--------+------+   +------+---------+------+
  (MRU is N3, LRU is N1)

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * c = capacity of the LRU Cache

Time Complexity: O(1) for both `get` and `put`
  * HashMap lookup, insertion, and deletion are O(1) average.
  * DLL node detachment and insertion after `head` only rewire 4 pointers.

Space Complexity: O(c)
  * Both the HashMap and the Doubly Linked List store at most `c` entries.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Why use a Doubly Linked List instead of a Singly Linked List or ArrayDeque?
  * Spoken Answer: "To remove an arbitrary node from the middle in O(1) time
    when `get` or `put` promotes it, you need its `prev` pointer. A singly
    linked list needs O(n) to find the previous node, and ArrayDeque can't
    delete a middle element in O(1)."

Q2: Why do you store `key` inside `Node` in addition to `value`?
  * Spoken Answer: "When the cache is full and we evict `tail.prev`, we need
    its `key` so we can remove that entry from the HashMap in O(1) time."

Q3: Why use dummy `head` and `tail` nodes?
  * Spoken Answer: "They eliminate null checks for empty lists and boundary
    cases when inserting at the front or evicting from the back."
*/
