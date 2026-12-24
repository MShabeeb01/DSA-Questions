class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> countMap = new HashMap<>(); // Tracks how often each char appears
        Queue<Integer> candidates = new LinkedList<>(); // Stores candidate indices in arrival order

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!countMap.containsKey(c)) {
                candidates.offer(i); // First time seeing c, so its index is a candidate
            }
            countMap.put(c, countMap.getOrDefault(c, 0) + 1); // Increment frequency

            // Remove stale candidates from the front that are now duplicates
            while (!candidates.isEmpty() && countMap.get(s.charAt(candidates.peek())) > 1) {
                candidates.poll();
            }
        }

        if (candidates.isEmpty()) {
            return -1; // No unique characters left
        } else {
            return candidates.peek(); // Earliest surviving unique index
        }
    }
}

/*
================================================================================
PART 2: SUMMARY OF THE APPROACH & LINE-BY-LINE EXPLANATION
================================================================================

Summary of the Approach:
We use a HashMap to count how many times each character appears, paired with
a Queue (FIFO: First-In, First-Out) to remember the indices of characters in
the exact order they first showed up. As we scan left to right, whenever a
character's count goes above 1, we pop any duplicate candidates from the front
of the queue. At the end, the front of the queue is the earliest unique index
(or -1 if none survived).

--------------------------------------------------------------------------------

Line: class Solution {
What it does: Declares the LeetCode solution container class.

--------------------------------------------------------------------------------

Line: public int firstUniqChar(String s) {
What it does: Main solver method that takes string s and returns the index of
the first non-repeating character, or -1 if none exists.

--------------------------------------------------------------------------------

Line: Map<Character, Integer> countMap = new HashMap<>();
What it does: Creates a frequency table mapping each character to how many
times it has appeared so far.

--------------------------------------------------------------------------------

Line: Queue<Integer> candidates = new LinkedList<>();
What it does: Creates a queue that holds candidate string indices in arrival
order so the earliest unique character stays near the front.

--------------------------------------------------------------------------------

Line: for (int i = 0; i < s.length(); i++) {
What it does: Loops through every character in s from left to right using
index i.

--------------------------------------------------------------------------------

Line: char c = s.charAt(i);
What it does: Reads the current character at index i for quick reuse.

--------------------------------------------------------------------------------

Line: if (!countMap.containsKey(c)) { candidates.offer(i); }
What it does: Checks if c is being seen for the very first time; if so, adds
its index i to the back of the queue as a potential answer.

--------------------------------------------------------------------------------

Line: countMap.put(c, countMap.getOrDefault(c, 0) + 1);
What it does: Updates (or initializes) the frequency count of c in countMap.

--------------------------------------------------------------------------------

Line: while (!candidates.isEmpty() && countMap.get(s.charAt(candidates.peek())) > 1) {
What it does: Checks the oldest candidate at the front of the queue; if its
character is now a duplicate (count > 1), keeps looping to evict it.

--------------------------------------------------------------------------------

Line: candidates.poll();
What it does: Removes the expired candidate index from the front of the queue.

--------------------------------------------------------------------------------

Line: if (candidates.isEmpty()) { return -1; } else { return candidates.peek(); }
What it does: Returns -1 if no unique characters remain, otherwise returns the
index at the front of the queue.

================================================================================
PART 3: STEP-BY-STEP ITERATION WITH VISUAL REPRESENTATION
================================================================================

Example: s = "level"
Indices:   0:'l', 1:'e', 2:'v', 3:'e', 4:'l'
Expected output: 2 (character 'v')

--- Step 1: i = 0, c = 'l' ---
  * Tested: Is 'l' in countMap? No.
  * Added:  Push index 0 to BACK of queue.
  * Updated countMap: {l: 1}
  * Eviction check: Front is 0 ('l'), count is 1 (not > 1) -> no deletion.
  * Queue state: [0 ('l')]

--- Step 2: i = 1, c = 'e' ---
  * Tested: Is 'e' in countMap? No.
  * Added:  Push index 1 to BACK of queue.
  * Updated countMap: {l: 1, e: 1}
  * Eviction check: Front is 0 ('l'), count is 1 -> no deletion.
  * Queue state: [0 ('l'), 1 ('e')]

--- Step 3: i = 2, c = 'v' ---
  * Tested: Is 'v' in countMap? No.
  * Added:  Push index 2 to BACK of queue.
  * Updated countMap: {l: 1, e: 1, v: 1}
  * Eviction check: Front is 0 ('l'), count is 1 -> no deletion.
  * Queue state: [0 ('l'), 1 ('e'), 2 ('v')]

--- Step 4: i = 3, c = 'e' ---
  * Tested: Is 'e' in countMap? Yes -> do NOT push to queue.
  * Updated countMap: {l: 1, e: 2, v: 1}
  * Eviction check: Front is 0 ('l'), count is 1 -> no deletion.
  * Queue state: [0 ('l'), 1 ('e'), 2 ('v')]

--- Step 5: i = 4, c = 'l' ---
  * Tested: Is 'l' in countMap? Yes -> do NOT push to queue.
  * Updated countMap: {l: 2, e: 2, v: 1}
  * Eviction check (while loop):
      1) Front is 0 ('l'), count is 2 (> 1) -> DELETE FROM FRONT!
         FRONT <-- [ X 0 ('l') | 1 ('e') | 2 ('v') ]
         Queue now: [1 ('e'), 2 ('v')]

      2) Front is 1 ('e'), count is 2 (> 1) -> DELETE FROM FRONT!
         FRONT <-- [ X 1 ('e') | 2 ('v') ]
         Queue now: [2 ('v')]

      3) Front is 2 ('v'), count is 1 (not > 1) -> stop deleting.
  * Queue state: [2 ('v')]

--- Final Return ---
  * candidates is NOT empty -> else branch runs -> return candidates.peek() = 2.

================================================================================
PART 4: TIME & SPACE COMPLEXITY
================================================================================

Variables:
  * n = length of the input string s
  * k = number of unique characters in s (at most 26 for lowercase English)

Time Complexity: O(n)
  * We visit each character once in the for-loop (O(n)).
  * Each index can be pushed into the queue at most once and popped from the
    front at most once, so all while-loop deletions across the whole run total
    at most O(n).

Space Complexity: O(k)  [which is O(1) for fixed lowercase English letters]
  * countMap stores up to k character counts.
  * candidates holds at most k indices at any moment.

================================================================================
PART 5: MOST PROBABLE INTERVIEW QUESTIONS
================================================================================

Q1: Can you optimize space even further without a queue?
  * Spoken Answer: "Yes. Because the alphabet size is tiny—like 26 lowercase
    letters—I can use a fixed size-26 int[] frequency array, do one pass to
    count frequencies, and a second pass over s to return the first index with
    count 1. That keeps space O(1) and avoids queue overhead."

Q2: Why is the queue-and-map approach still useful in interviews?
  * Spoken Answer: "It naturally handles a streaming input where you don't
    know the full string upfront and want to query the first unique character
    so far in O(1) amortized time."

Q3: What edge cases should we double-check?
  * Spoken Answer: "Empty strings or strings where every character repeats
    (like 'aabb') should return -1. Also, if the input isn't limited to ASCII
    lowercase letters, HashMap + Queue still works cleanly without resizing
    a fixed array."
*/
