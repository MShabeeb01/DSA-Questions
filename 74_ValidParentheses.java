import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>(); // Stores unmatched opening brackets

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i); // Current character

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch); // Push opening bracket
            } else {
                if (st.isEmpty()) {
                    return false; // Closing bracket with no opening bracket
                }
                char top = st.peek(); // Most recent opening bracket
                if ((ch == ')' && top == '(') ||
                    (ch == '}' && top == '{') ||
                    (ch == ']' && top == '[')) {
                    st.pop(); // Matched pair, remove opening bracket
                } else {
                    return false; // Mismatched brackets
                }
            }
        }

        return st.isEmpty(); // Valid iff every opening bracket was closed
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Core Approach Summary:
We use a stack (LIFO) to check whether every opening bracket has a matching
closing bracket in the right order. Whenever we see an opening bracket, we
push it onto the stack. Whenever we see a closing bracket, we check that the
stack is not empty and that its top is the matching opening bracket; if so,
we pop it. At the end, the string is valid only if no unmatched opening
brackets remain.

Line-by-Line Explanation:

Line: class Solution {
What it does: Defines the LeetCode-style solution class.
--------------------------------------------------------------------------------

Line: public boolean isValid(String s) {
What it does: Declares the solver method that returns true if the bracket
string s is valid, and false otherwise.
--------------------------------------------------------------------------------

Line: Stack<Character> st = new Stack<>();
What it does: Creates an empty stack to keep track of opening brackets waiting
to be closed.
--------------------------------------------------------------------------------

Line: for (int i = 0; i < s.length(); i++) {
What it does: Loops through the string one character at a time from left to
right.
--------------------------------------------------------------------------------

Line: char ch = s.charAt(i);
What it does: Reads the current character at index i.
--------------------------------------------------------------------------------

Line: if (ch == '(' || ch == '{' || ch == '[') { st.push(ch); }
What it does: If ch is an opening bracket, pushes it onto the top of the stack.
--------------------------------------------------------------------------------

Line: else { ... }
What it does: Handles the case where ch is a closing bracket.
--------------------------------------------------------------------------------

Line: if (st.isEmpty()) { return false; }
What it does: If there is no opening bracket to match this closing bracket,
immediately returns false.
--------------------------------------------------------------------------------

Line: char top = st.peek();
What it does: Looks at the most recently opened (unclosed) bracket on top of
the stack without removing it.
--------------------------------------------------------------------------------

Line: if ((ch == ')' && top == '(') || ...) { st.pop(); }
What it does: If ch matches top, pops the opening bracket off the stack
because that pair is now resolved.
--------------------------------------------------------------------------------

Line: else { return false; }
What it does: If ch does not match top, returns false due to a bracket
mismatch.
--------------------------------------------------------------------------------

Line: return st.isEmpty();
What it does: After the loop finishes, returns true if all brackets were
matched (stack empty), or false if any opening brackets were left unclosed.
--------------------------------------------------------------------------------

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Input: s = "({[]})"

Step 1: i = 0, ch = '('
- Action: Opening bracket -> pushed '('
- Stack (bottom -> top): ['(']  (TOP: '(')

Step 2: i = 1, ch = '{'
- Action: Opening bracket -> pushed '{'
- Stack (bottom -> top): ['(', '{']  (TOP: '{')

Step 3: i = 2, ch = '['
- Action: Opening bracket -> pushed '['
- Stack (bottom -> top): ['(', '{', '[']  (TOP: '[')

Step 4: i = 3, ch = ']'
- Tested: top is '[', matches ']'
- Deleted from top of stack: '['
- Visual deletion:
  Before: ['(', '{', '[']
                        ^ pop() from top
  After:  ['(', '{']  (TOP: '{')

Step 5: i = 4, ch = '}'
- Tested: top is '{', matches '}'
- Deleted from top of stack: '{'
- Visual deletion:
  Before: ['(', '{']
                   ^ pop() from top
  After:  ['(']  (TOP: '(')

Step 6: i = 5, ch = ')'
- Tested: top is '(', matches ')'
- Deleted from top of stack: '('
- Visual deletion:
  Before: ['(']
              ^ pop() from top
  After:  []  (TOP: none)

End Check:
- st.isEmpty() is true -> returns true.

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
- n = length of the input string s.

Time Complexity:
- O(n) — We visit each character in s once, and each push/peek/pop takes
  constant time.

Space Complexity:
- O(n) — In the worst case (e.g., "((((((("), all n characters are opening
  brackets and sit on the stack at the same time.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. Why do we check st.isEmpty() before calling peek() or pop()?
   Spoken answer: "If the string starts with or has an extra closing bracket
   like ']', calling peek() or pop() on an empty stack throws an exception.
   Checking st.isEmpty() lets us immediately return false."

2. Why isn't a counter per bracket type (e.g., countRound, countCurly) enough?
   Spoken answer: "Counters ignore ordering. For example, '([)]' has balanced
   counts for each bracket type, but the nesting order is wrong. A stack
   enforces LIFO matching."

3. Can you make the matching logic cleaner?
   Spoken answer: "Yes. Instead of checking pairs in an if-else, you can push
   the expected closing bracket when you see an opening one, or use a Map of
   closing-to-opening brackets so adding new bracket types is easy."
*/
