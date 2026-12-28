// Define a class named Solution that contains our algorithm
class Solution 
{
    // Method to move all zeroes in the array to the END while preserving
    // the relative order of all NON-ZERO elements.
    // The operation is performed IN-PLACE (no extra array is used).
    // @param nums : the input integer array containing zeroes and non-zeroes
    // @return     : void (the array is modified in place)
    public void moveZeroes(int[] nums) 
    {
        // 'left' is the "write" pointer — it points to the NEXT position
        // where the next NON-ZERO element should be placed.
        // It starts at 0, meaning the first non-zero we find goes to index 0.
        int left = 0;

        // 'right' is the "read" pointer — it scans the entire array
        // from left to right looking for NON-ZERO elements.
        // It starts at 0 because we must examine every element.
        int right = 0;

        // ---------- PASS 1: Compact all non-zero elements to the front ----------
        // Iterate through the array using the 'right' pointer.
        for (int i = 0; i < nums.length; i++)
        {
            // Check if the element at 'right' is NON-ZERO
            if (nums[right] != 0)
            {
                // If it is non-zero, copy it into the slot pointed to by 'left'.
                // This "compacts" all non-zero values to the front of the array,
                // preserving their original relative order.
                nums[left] = nums[right];

                // Advance the write pointer so the NEXT non-zero goes
                // into the next slot.
                left++;
            }

            // Always advance the read pointer to examine the next element,
            // regardless of whether the current element was zero or non-zero.
            right++;
        }

        // ---------- PASS 2: Fill the remaining slots with zeroes ----------
        // After Pass 1, indices [0 .. left-1] contain all non-zero elements
        // in their correct order, and indices [left .. length-1] still hold
        // leftover values (possibly duplicates from the compaction).
        //
        // We now overwrite everything from index 'left' onwards with 0.
        for (int i = left; i < nums.length; i++)
        {
            // Set each remaining slot to 0
            nums[i] = 0;
        }
        
        // NOTE: No explicit return needed — the array is modified in place.
        // The caller sees the updated array directly.
    }
}


/*
================================================================================
                              DESCRIPTION
================================================================================

PROBLEM:
--------
Given an integer array 'nums', move all 0's to the end of it while
maintaining the relative order of the non-zero elements.

The operation must be performed IN-PLACE without making a copy of the array.

EXAMPLE 1:
----------
Input : nums = [0, 1, 0, 3, 12]
Output:       [1, 3, 12, 0, 0]
Explanation:
  The non-zero elements [1, 3, 12] keep their original order.
  All zeroes are pushed to the end.

EXAMPLE 2:
----------
Input : nums = [0]
Output:       [0]

--------------------------------------------------------------------------------
APPROACH: TWO-POINTER TECHNIQUE (OVERWRITE + FILL)
--------------------------------------------------
This solution uses the classic "two-pointer compaction" pattern:

  - LEFT POINTER  ('left')  : Points to the NEXT slot where the next
                              non-zero element should be written.
                              Advances ONLY when a non-zero is found.

  - RIGHT POINTER ('right') : Scans every element of the array from
                              left to right.
                              Advances on EVERY iteration.

Algorithm (Two Passes):
  ----------------------
  PASS 1 — Compact non-zeroes to the front:
    - Use 'right' to scan the entire array.
    - Whenever nums[right] != 0, copy it into nums[left] and increment 'left'.
    - This effectively "packs" all non-zero values at the front of the array,
      preserving their original relative order.

  PASS 2 — Fill the tail with zeroes:
    - After Pass 1, indices [0 .. left-1] hold all the non-zero elements.
    - Overwrite every index from 'left' to the end with 0.
    - Now zeroes occupy the end of the array, as required.

WHY IT WORKS:
-------------
- The 'right' pointer guarantees we visit every element exactly once.
- The 'left' pointer lags behind 'right' and marks the boundary of the
  compacted non-zero region.
- Since we always write non-zeroes in the order we encounter them,
  the relative order is automatically preserved.
- The second pass cleanly overwrites any stale values (duplicates from
  the compaction step) with zeroes, so no information leaks.

--------------------------------------------------------------------------------
COMPLEXITY ANALYSIS:
--------------------
Time Complexity  : O(N)
                   N = number of elements in the array.
                   - Pass 1 visits each element once.
                   - Pass 2 visits at most N elements.
                   Total = O(N) + O(N) = O(N).

Space Complexity : O(1)
                   No extra arrays, lists, or hash sets are allocated.
                   Only the two integer pointers ('left' and 'right') are used.
                   The algorithm is truly IN-PLACE.

--------------------------------------------------------------------------------
DRY RUN (Example: nums = [0, 1, 0, 3, 12]):
------------------------------------------
Initial: left=0, right=0, nums=[0, 1, 0, 3, 12]

i=0: nums[right]=nums[0]=0    -> skip.                   right=1
i=1: nums[right]=nums[1]=1    -> nums[0]=1, left=1.     right=2
                                          nums=[1, 1, 0, 3, 12]
i=2: nums[right]=nums[2]=0    -> skip.                   right=3
i=3: nums[right]=nums[3]=3    -> nums[1]=3, left=2.     right=4
                                          nums=[1, 3, 0, 3, 12]
i=4: nums[right]=nums[4]=12   -> nums[2]=12, left=3.    right=5
                                          nums=[1, 3, 12, 3, 12]

Pass 1 ends. left = 3.

Pass 2: fill from index 3 to 4 with 0:
    nums[3] = 0  -> nums=[1, 3, 12, 0, 12]
    nums[4] = 0  -> nums=[1, 3, 12, 0, 0]   ✅

Result: [1, 3, 12, 0, 0] — CORRECT!

--------------------------------------------------------------------------------
EDGE CASES HANDLED:
-------------------
- All zeros      [0, 0, 0]        -> Pass 1: left stays 0. Pass 2: fills
                                     everything with 0. Result: [0, 0, 0]. ✅
- No zeros       [1, 2, 3]        -> Pass 1: left=3. Pass 2: nothing to fill.
                                     Result: [1, 2, 3]. ✅
- Single zero    [0]              -> Result: [0]. ✅
- Single non-zero[5]              -> Result: [5]. ✅
- Zeroes at end  [1, 2, 0, 0]     -> Result: [1, 2, 0, 0]. ✅
- Zeroes at start[0, 0, 1, 2]     -> Result: [1, 2, 0, 0]. ✅

--------------------------------------------------------------------------------
ALTERNATIVE APPROACH (First Commented Solution — SWAP-BASED):
-------------------------------------------------------------
The commented-out solution uses a SWAP-based single-pass approach:

    int left = 0;
    for (int right = 0; right < nums.length; right++)
    {
        if (nums[left] == 0 && nums[right] != 0)
        {
            // SWAP nums[left] and nums[right]
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
        }
        if (nums[left] != 0)
            left++;
    }

HOW IT DIFFERS:
  - It SWAPS elements rather than overwriting and refilling.
  - It works in a SINGLE pass (no second loop needed).
  - It's slightly faster in practice (one loop instead of two).
  - However, the swap-based logic can be more error-prone to reason about,
    and involves extra write operations per swap.

COMPARISON TABLE:
-----------------
| Aspect              | Overwrite + Fill (current) | Swap-based (commented) |
|---------------------|----------------------------|------------------------|
| Number of passes    | 2                          | 1                      |
| Write operations    | ~N (worst case)            | ~2× swaps              |
| Code clarity        | Very clear, intuitive      | Slightly trickier      |
| Correctness         | Easy to prove              | Needs careful logic    |
| Performance         | Slightly slower (2 passes) | Slightly faster        |

Both solutions are O(N) time and O(1) space — both are acceptable.

--------------------------------------------------------------------------------
WHY THIS SOLUTION IS OPTIMAL:
-----------------------------
- Achieves the theoretical minimum time complexity of O(N) — every element
  must be examined at least once.
- Uses O(1) extra space — no auxiliary data structures.
- The overwrite-then-fill strategy is INTUITIVE and EASY TO PROVE CORRECT,
  making it a great choice for readability and maintainability.
- Preserves the original relative order of non-zero elements, as required.

================================================================================
*/