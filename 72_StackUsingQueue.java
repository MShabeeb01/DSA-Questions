class MyStack {
    private Queue<Integer> q1; // Main queue; front is always the stack top
    private Queue<Integer> q2; // Helper queue used to reorder on push

    public MyStack() {
        q1 = new LinkedList<>(); // Initialize main queue
        q2 = new LinkedList<>(); // Initialize helper queue
    }

    public void push(int x) {
        while (!q1.isEmpty()) {
            q2.add(q1.remove()); // Move existing elements to helper queue
        }
        q1.add(x); // Put new element at the front of q1
        while (!q2.isEmpty()) {
            q1.add(q2.remove()); // Restore elements behind x
        }
    }

    public int pop() {
        return q1.remove(); // Remove and return top element in O(1)
    }

    public int top() {
        return q1.peek(); // Peek top element in O(1)
    }

    public boolean empty() {
        return q1.isEmpty(); // Stack is empty iff q1 is empty
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Core Approach Summary:
We build a LIFO stack (Last-In, First-Out) using two FIFO queues (First-In,
First-Out). The trick is to make push() do the heavy lifting so that pop() and
top() stay instant (O(1)). Every time we push a new value x, we temporarily
move all existing items from q1 to q2, insert x into the empty q1, and then
move everything back from q2 behind x. That keeps the newest item right at the
front of q1.

Line-by-Line Explanation:

Line: class MyStack {
What it does: Defines the LeetCode-style class representing the stack.
--------------------------------------------------------------------------------

Line: private Queue<Integer> q1; / private Queue<Integer> q2;
What it does: Declares two queues—q1 holds the stack in LIFO order, and q2
acts as a temporary scratchpad during push().
--------------------------------------------------------------------------------

Line: public MyStack() { ... }
What it does: Constructor that creates both queues as LinkedList instances so
they are ready to use when the stack is created.
--------------------------------------------------------------------------------

Line: while (!q1.isEmpty()) { q2.add(q1.remove()); }
What it does: Drains every existing element from the front of q1 and appends it
to the back of q2, freeing up q1.
--------------------------------------------------------------------------------

Line: q1.add(x);
What it does: Inserts the newly pushed element x into q1. Because q1 is empty,
x becomes the front element.
--------------------------------------------------------------------------------

Line: while (!q2.isEmpty()) { q1.add(q2.remove()); }
What it does: Moves all previous elements back from q2 to the rear of q1, so
they sit behind x in their original relative order.
--------------------------------------------------------------------------------

Line: public int pop() { return q1.remove(); }
What it does: Removes and returns the front element of q1, which is always the
most recently pushed (top) stack element.
--------------------------------------------------------------------------------

Line: public int top() { return q1.peek(); }
What it does: Returns the front element of q1 without removing it.
--------------------------------------------------------------------------------

Line: public boolean empty() { return q1.isEmpty(); }
What it does: Returns true if q1 has no elements left, otherwise false.
--------------------------------------------------------------------------------

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Operations: push(1) -> push(2) -> push(3) -> top() -> pop() -> pop()

Step 1: push(1)
- Added: 1
- q1 was empty, so no moves to q2.
- q1: [FRONT 1]
- q2: []

Step 2: push(2)
- Added/Tested: 2
- Move from q1 to q2 (removing from front of q1, adding to back of q2):
  q1: []                 | q2: [1]
- Insert 2 into q1:
  q1: [FRONT 2]          | q2: [1]
- Move back from q2 to q1 (removing from front of q2, adding to back of q1):
  q1: [FRONT 2, 1]       | q2: []

Step 3: push(3)
- Added/Tested: 3
- Move from q1 to q2:
  q1: [FRONT 1]          | q2: [2]      (deleted 2 from front of q1)
  q1: []                 | q2: [2, 1]   (deleted 1 from front of q1)
- Insert 3 into q1:
  q1: [FRONT 3]          | q2: [2, 1]
- Move back from q2 to q1:
  q1: [FRONT 3, 2]       | q2: [1]      (deleted 2 from front of q2)
  q1: [FRONT 3, 2, 1]    | q2: []       (deleted 1 from front of q2)

Step 4: top()
- Tested/Returned: 3 (peeked from front of q1, nothing deleted)
- q1: [FRONT 3, 2, 1]    | q2: []

Step 5: pop()
- Deleted from front of q1: 3 (returned 3)
- Visual deletion:
  Before: [FRONT 3, 2, 1]
                 ^ remove()
  After:  q1: [FRONT 2, 1] | q2: []

Step 6: pop()
- Deleted from front of q1: 2 (returned 2)
- Visual deletion:
  Before: [FRONT 2, 1]
                 ^ remove()
  After:  q1: [FRONT 1]    | q2: []

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
- n = current number of elements stored in the stack.

Time Complexity:
- push(x): O(n) — Every existing element is removed from q1, added to q2, and
  moved back to q1, so work scales linearly with n.
- pop(): O(1) — Directly removes the front element of q1.
- top(): O(1) — Directly reads the front element of q1.
- empty(): O(1) — Checks q1's size/emptiness flag.

Space Complexity:
- O(n) — Across q1 and q2 combined, we store each of the n elements once.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. Can you optimize this to use only one queue?
   Spoken answer: "Yes. On push(x), I add x to the queue and then rotate the
   previous size - 1 elements from the front to the back. That gives the same
   O(n) push and O(1) pop/top while cutting helper-queue overhead."

2. What is the trade-off if the interviewer asks for O(1) push instead?
   Spoken answer: "You can make push() O(1) by just appending to a queue and
   tracking the top element, which makes pop() O(n) because you have to rotate
   or drain elements to get the last one. Which design is better depends on
   which operation is called more often."

3. What happens on pop() or top() if the stack is empty?
   Spoken answer: "LinkedList.remove() and element() throw NoSuchElementException,
   while peek() returns null (which would unbox to NullPointerException if
   assigned to primitive int). In a real interview I'd mention checking empty()
   first or guarding with an exception."
*/
