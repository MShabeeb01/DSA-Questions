class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreaterMap = new HashMap<>(); // Maps nums2[i] -> next greater element
        Stack<Integer> st = new Stack<>(); // Monotonic decreasing stack for nums2

        for (int i = nums2.length - 1; i >= 0; i--) {
            int curr = nums2[i];

            while (!st.isEmpty() && st.peek() <= curr) {
                st.pop(); // Remove smaller/equal candidates to the right
            }

            if (st.isEmpty()) {
                nextGreaterMap.put(curr, -1); // No greater element to the right
            } else {
                nextGreaterMap.put(curr, st.peek()); // Stack top is the next greater element
            }

            st.push(curr); // Push current value as future candidate
        }

        int[] ans = new int[nums1.length]; // Result array aligned with nums1
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = nextGreaterMap.get(nums1[i]); // Lookup next greater element
        }

        return ans;
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Core Approach Summary:
We combine a monotonic decreasing stack with a HashMap to solve Next Greater
Element I (LeetCode 496)[cite: 5]. First, we scan nums2 from right to left
using a stack to compute the next greater element for every number in nums2,
storing each (value -> nextGreater) pair in a map[cite: 5]. Second, we loop
through nums1 and look up each answer in O(1) time[cite: 5].

Line-by-Line Explanation:

Line: class Solution {
What it does: Defines the LeetCode-style solution class.
--------------------------------------------------------------------------------

Line: public int[] nextGreaterElement(int[] nums1, int[] nums2) {
What it does: Declares the solver method taking nums1 and nums2 and returning
an int[] of answers for nums1[cite: 5].
--------------------------------------------------------------------------------

Line: Map<Integer, Integer> nextGreaterMap = new HashMap<>();
What it does: Creates a hash map to store each element of nums2 along with its
next greater element to the right[cite: 5].
--------------------------------------------------------------------------------

Line: Stack<Integer> st = new Stack<>();
What it does: Creates a stack to maintain candidate next-greater values from
the right side of nums2[cite: 5].
--------------------------------------------------------------------------------

Line: for (int i = nums2.length - 1; i >= 0; i--) {
What it does: Iterates through nums2 backwards so right-side candidates are
already processed when visiting index i.
--------------------------------------------------------------------------------

Line: int curr = nums2[i];
What it does: Reads the current element from nums2.
--------------------------------------------------------------------------------

Line: while (!st.isEmpty() && st.peek() <= curr) { st.pop(); }
What it does: Pops any elements on top of the stack that are <= curr because
curr blocks them from being next greater elements for anything to the left.
--------------------------------------------------------------------------------

Line: nextGreaterMap.put(curr, st.isEmpty() ? -1 : st.peek());
What it does: Saves -1 if no greater element exists to the right of curr;
otherwise saves the stack top as curr's next greater element.
--------------------------------------------------------------------------------

Line: st.push(curr);
What it does: Pushes curr onto the stack so elements to the left can use it
as a candidate.
--------------------------------------------------------------------------------

Line: int[] ans = new int[nums1.length];
What it does: Allocates the output array with the same length as nums1.
--------------------------------------------------------------------------------

Line: for (int i = 0; i < nums1.length; i++) { ans[i] = nextGreaterMap.get(nums1[i]); }
What it does: Fills ans by looking up each element of nums1 in the precomputed
map.
--------------------------------------------------------------------------------

Line: return ans;
What it does: Returns the final result array.
--------------------------------------------------------------------------------

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example Input: nums1 = [4, 1, 2], nums2 = [1, 3, 4, 2][cite: 5]

Phase 1: Build nextGreaterMap from nums2 (right to left)[cite: 5]

Step 1: i = 3, curr = 2
- Tested: stack is empty
- Map put: 2 -> -1
- Added: pushed 2
- Stack (bottom -> top): [2]  | Map: {2=-1}

Step 2: i = 2, curr = 4
- Tested & Deleted from top of stack: 2 <= 4
- Visual deletion:
  Before: [2]
           ^ pop() 2
  After:  []
- Map put: 4 -> -1
- Added: pushed 4
- Stack (bottom -> top): [4]  | Map: {2=-1, 4=-1}

Step 3: i = 1, curr = 3
- Tested: top is 4 (> 3), no pop
- Map put: 3 -> 4
- Added: pushed 3
- Stack (bottom -> top): [4, 3]  | Map: {2=-1, 4=-1, 3=4}

Step 4: i = 0, curr = 1
- Tested: top is 3 (> 1), no pop
- Map put: 1 -> 3
- Added: pushed 1
- Stack (bottom -> top): [4, 3, 1]  | Map: {2=-1, 4=-1, 3=4, 1=3}

Phase 2: Build ans from nums1[cite: 5]

- i = 0, nums1[0] = 4 -> lookup -1 -> ans = [-1, _, _]
- i = 1, nums1[1] = 1 -> lookup 3  -> ans = [-1, 3, _]
- i = 2, nums1[2] = 2 -> lookup -1 -> ans = [-1, 3, -1]

Final Output: [-1, 3, -1][cite: 5]

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
- n = length of nums1[cite: 5].
- m = length of nums2[cite: 5].

Time Complexity:
- O(m + n) — Processing nums2 with the monotonic stack takes O(m) time (each
  element is pushed and popped at most once), and looking up all n elements of
  nums1 takes O(n) time.

Space Complexity:
- O(m) — The HashMap and Stack each store up to m elements from nums2 (plus
  O(n) for the output array ans).

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

1. Why do we use a HashMap here instead of just an index array like in Next Greater Element II?
   Spoken answer: "nums1 is a subset of nums2, so we don't directly have each
   element's index in nums2. Mapping value -> nextGreater lets us answer every
   nums1 query in O(1)."

2. Does this solution still work if nums2 contains duplicate values?
   Spoken answer: "LeetCode 496 guarantees unique elements, so value-keyed
   maps are safe. If duplicates were allowed, you'd need to map indices or
   track occurrences carefully."

3. Can you do the stack pass left-to-right instead of right-to-left?
   Spoken answer: "Yes. Going left-to-right, while the stack isn't empty and
   curr > st.peek(), you pop smaller elements and record nextGreaterMap.put(st.pop(), curr).
   Anything left on the stack at the end maps to -1."
*/
