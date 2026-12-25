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
recently used entry when full[cite: 6].

Summary of the Approach:
We combine a HashMap with a Doubly Linked List (DLL) using dummy `head` and
`tail` nodes[cite: 6]. The HashMap gives O(1) lookup from `key` to `Node`,
while the DLL keeps recency order: nodes right after `head` are Most Recently
Used (MRU), and nodes right before `tail` are Least Recently Used (LRU)[cite: 6].
Every `get` or existing `put` promotes the node to the front; a full `put`
evicts the node right before `tail`.

--------------------------------------------------------------------------------

Line: class LRUCache {
What it does: Declares the LeetCode cache class (`LRUCache` instead of
`Solution`, matching LeetCode's design problem signature).

--------------------------------------------------------------------------------

Line: private static class Node { ... }
What it does: Defines a doubly linked list node storing `key`, `value`, `prev`,
and `next` pointers.

--------------------------------------------------------------------------------

Line: private final Map<Integer, Node> map = new HashMap<>();
What it does: Maps each cache key directly to its Node for instant O(1)
access and deletion.

--------------------------------------------------------------------------------

Line: private final Node head = new Node(-1, -1); / tail = new Node(-1, -1);
What it does: Creates sentinel nodes so inserting and removing nodes never
needs null-pointer edge checks for empty lists.

--------------------------------------------------------------------------------

Line: public LRUCache(int capacity) { ... }
What it does: Saves `capacity` and connects `head` and `tail` into an empty
doubly linked list.

--------------------------------------------------------------------------------

Line: public int get(int key) { ... }
What it does: Returns `-1` if absent; otherwise promotes the node right after
`head` and returns its value.

--------------------------------------------------------------------------------

Line: public void put(int key, int value) { ... }
What it does: Updates and promotes an existing key; if inserting a new key at
full capacity, evicts `tail.prev` from both the DLL and HashMap, then inserts
the new node after `head`.

--------------------------------------------------------------------------------

Line: insertAfterHead(Node node)
What it does: Links `node` into the MRU position right after `head`.

--------------------------------------------------------------------------------

Line: removeNode(Node node)
What it does: Unlinks `node` from its current neighbors in O(1) time.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example (from the slide): capacity = 2
Operations: put(1,1), put(2,2), get(1), put(3,3)[cite: 6]
DLL order: HEAD <-> [MRU ... LRU] <-> TAIL

--- Operation 1: put(1, 1) ---
  * Tested: key 1 not in map, size 0 < 2.
  * Added:  Node(1,1) inserted after HEAD.
  * Map: {1: (1,1)}
  * DLL: HEAD <-> (1,1) <-> TAIL

--- Operation 2: put(2, 2) ---
  * Tested: key 2 not in map, size 1 < 2.
  * Added:  Node(2,2) inserted after HEAD.
  * Map: {1: (1,1), 2: (2,2)}
  * DLL: HEAD <-> (2,2) <-> (1,1) <-> TAIL

--- Operation 3: get(1) ---
  * Tested: key 1 found in map -> returns 1.
  * Promoted: removeNode((1,1)) then insertAfterHead((1,1)).
  * DLL: HEAD <-> (1,1) <-> (2,2) <-> TAIL

--- Operation 4: put(3, 3) ---
  * Tested: key 3 not in map, size 2 == capacity -> EVICT LRU!
  * Deleted from DLL (before TAIL):
      HEAD <-> (1,1) <-> [ X (2,2) ] <-> TAIL
      DLL after removeNode: HEAD <-> (1,1) <-> TAIL
  * Deleted from Map: remove key 2 -> Map: {1: (1,1)}
  * Added: insertAfterHead(Node(3,3)) -> Map: {1: (1,1), 3: (3,3)}
  * DLL: HEAD <-> (3,3) <-> (1,1) <-> TAIL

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
