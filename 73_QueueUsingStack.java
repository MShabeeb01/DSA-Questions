class MyQueue {
    private Stack<Integer> s1; // Main stack; top is always the queue front
    private Stack<Integer> s2; // Helper stack used to reorder on push

    public MyQueue() {
        s1 = new Stack<>(); // Initialize main stack
        s2 = new Stack<>(); // Initialize helper stack
    }

    public void push(int x) {
        while (!s1.isEmpty()) {
            s2.push(s1.pop()); // Move existing elements to helper stack
        }
        s1.push(x); // Put new element at the bottom of s1
        while (!s2.isEmpty()) {
            s1.push(s2.pop()); // Restore elements on top of x
        }
    }

    public int pop() {
        return s1.pop(); // Remove and return front element in O(1)
    }

    public int peek() {
        return s1.peek(); // Peek front element in O(1)
    }

    public boolean empty() {
        return s1.isEmpty(); // Queue is empty iff s1 is empty
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Core Approach Summary:
We build a FIFO queue (First-In, First-Out) using two LIFO stacks (Last-In,
First-Out). Just like the whiteboard steps, push(x) does the reordering so that
pop() and peek() stay instant (O(1)). Every time we push a new value x, we
pop all existing items from s1 into s2, push x onto the empty s1, and pop
everything back from s2 onto s1. That keeps the oldest item right at the top
of s1.

Line-by-Line Explanation:

Line: class MyQueue {
What it does: Defines the LeetCode-style class representing the queue.
--------------------------------------------------------------------------------

Line: private Stack<Integer> s1; / private Stack<Integer> s2;
What it does: Declares two stacks—s1 stores the queue in FIFO order (top is
front), and s2 acts as a temporary scratchpad during push().
--------------------------------------------------------------------------------

Line: public MyQueue() { ... }
What it does: Constructor that creates both Stack instances so they are ready
when the queue is created.
--------------------------------------------------------------------------------

Line: while (!s1.isEmpty()) { s2.push(s1.pop()); }
What it does: Drains every existing element from the top of s1 and pushes it
onto s2, reversing their order temporarily and clearing s1.
--------------------------------------------------------------------------------

Line: s1.push(x);
What it does: Inserts the new element x into the empty s1 so it sits at the
very bottom (last to leave).
--------------------------------------------------------------------------------

Line: while (!s2.isEmpty()) { s1.push(s2.pop()); }
What it does: Reverses the elements back from s2 onto s1, placing all older
elements above x so the oldest item is back at the top of s1.
--------------------------------------------------------------------------------

Line: public int pop() { return s1.pop(); }
What it does: Removes and returns the top of s1, which is always the front
(oldest) element of the queue.
--------------------------------------------------------------------------------

Line: public int peek() { return s1.peek(); }
What it does: Returns the top of s1 without removing it.
--------------------------------------------------------------------------------

Line: public boolean empty() { return s1.isEmpty(); }
What it does: Returns true if s1 has no elements left, otherwise false.
--------------------------------------------------------------------------------

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Operations: push(1) -> push(2) -> push(3) -> peek() -> pop() -> pop()

Step 1: push(1)
- Added: 1
- s1 was empty, so no moves to s2.
- s1 (bottom -> top): [1]  (TOP: 1)
- s2: []

Step 2: push(2)
- Added/Tested: 2
- Pop from s1, push to s2:
  s1: []                 | s2: [1]         (popped 1 from top of s1)
- Push 2 to s1:
  s1: [2]                | s2: [1]
- Pop from s2, push to s1:
  s1: [2, 1]             | s2: []          (popped 1 from top of s2; TOP of s1 is 1)

Step 3: push(3)
- Added/Tested: 3
- Pop from s1, push to s2:
  s1: [2]                | s2: [1]         (popped 1 from top of s1)
  s1: []                 | s2: [1, 2]      (popped 2 from top of s1)
- Push 3 to s1:
  s1: [3]                | s2: [1, 2]
- Pop from s2, push to s1:
  s1: [3, 2]             | s2: [1]         (popped 2 from top of s2)
  s1: [3, 2, 1]          | s2: []          (popped 1 from top of s2; TOP of s1 is 1)

Step 4: peek()
- Tested/Returned: 1 (peeked top of s1, nothing deleted)
- s1: [3, 2, 1] (TOP: 1) | s2: []

Step 5: pop()
- Deleted from top of s1: 1 (returned 1)
- Visual deletion:
  Before: [3, 2, 1]
                  ^ pop() from top
  After:  s1: [3, 2] (TOP: 2) | s2: []

Step 6: pop()
- Deleted from top of s1: 2 (returned 2)
- Visual deletion:
  Before: [3, 2]
               ^ pop() from top
  After:  s1: [3] (TOP: 3) | s2: []

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
- n = current number of elements stored in the queue.

Time Complexity:
- push(x): O(n) — Every existing element is popped from s1, pushed to s2, and
  popped back to s1.
- pop(): O(1) — Directly pops the top of s1.
- peek(): O(1) — Directly reads the top of s1.
- empty(): O(1) — Checks whether s1 is empty.

Space Complexity:
- O(n) — Across s1 and s2 combined, each of the n elements is stored once.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. Can we optimize this so push() is O(1) and pop()/peek() are amortized O(1)?
   Spoken answer: "Yes. Keep an input stack for push() in O(1), and an output
   stack for pop()/peek(). Only transfer elements from input to output when
   output is empty. Each element moves at most once, so pop/peek are amortized
   O(1)."

2. Why is this expensive-push version still worth knowing?
   Spoken answer: "It matches a straightforward mental model when reads/pops
   are much more frequent than writes, or when an interviewer specifically asks
   for the eager-reordering design before asking for the amortized two-stack
   optimization."

3. Why might an interviewer prefer ArrayDeque over java.util.Stack?
   Spoken answer: "java.util.Stack is a legacy synchronized class (extends
   Vector), so Deque/ArrayDeque is usually preferred in production Java for
   less locking overhead. In LeetCode solutions Stack is fine, as long as you
   know the trade-off."
*/
