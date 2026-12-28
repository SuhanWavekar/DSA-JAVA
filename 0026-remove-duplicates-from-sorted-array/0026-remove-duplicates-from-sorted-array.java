// Define a class named Solution that contains our algorithm
class Solution 
{
    // Method to remove duplicates from a SORTED array IN-PLACE
    // and return the new length of the array after removing duplicates
    // @param nums : the input sorted array of integers
    // @return     : the number of unique elements (new logical length)
    public int removeDuplicates(int[] nums)
    {
        // 'i' is the "slow" pointer — it points to the last position
        // where a unique element has been placed.
        // It starts at 0 because the first element is always unique
        // (in a sorted array, the first element cannot be a duplicate of anything before it).
        int i = 0;

        // 'j' is the "fast" pointer — it scans through the array from left to right
        // looking for elements that are DIFFERENT from the last unique element.
        // It starts at 1 because index 0 is already considered unique.
        for (int j = 1; j < nums.length; j++)
        {
            // Compare the current fast-pointer element (nums[j])
            // against the last unique element (nums[i]).
            // Since the array is SORTED, any duplicate of nums[i] will appear
            // immediately next to it. So a simple inequality check is enough.
            if (nums[i] != nums[j])
            {
                // We found a NEW unique element!
                // Step 1: Move the slow pointer forward to the next slot
                //         where this new unique value should be written.
                i++;

                // Step 2: Overwrite the slot at index 'i' with the new unique value.
                //         This effectively "compacts" the unique values
                //         to the front of the array.
                nums[i] = nums[j];
            }
            // If nums[i] == nums[j], the element is a duplicate — simply skip it.
            // The fast pointer 'j' will keep moving forward on its own.
        }

        // After the loop, unique elements occupy indices 0 through 'i' inclusive.
        // Therefore, the new length of the array is (i + 1).
        return i + 1;
    }
}

/*
================================================================================
                              DESCRIPTION
================================================================================

PROBLEM:
--------
Given a SORTED integer array 'nums', remove the duplicates IN-PLACE such that
each unique element appears only ONCE. Return the new length of the array.

The relative order of the elements must be preserved.
The elements beyond the returned length do not matter.

EXAMPLE 1:
----------
Input : nums = [1, 1, 2]
Output: 2, nums = [1, 2, _]
Explanation:
  The first two elements become [1, 2], and the new length is 2.

EXAMPLE 2:
----------
Input : nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
Output: 5, nums = [0, 1, 2, 3, 4, _, _, _, _, _]
Explanation:
  Unique elements are 0, 1, 2, 3, 4 — a total of 5 unique values.

--------------------------------------------------------------------------------
APPROACH: TWO-POINTER TECHNIQUE
-------------------------------
This solution uses the classic "slow pointer / fast pointer" pattern:

  - SLOW pointer 'i' : tracks the position of the last confirmed UNIQUE element.
                       Only advances when we find a new unique value.

  - FAST pointer 'j' : scans every element in the array from left to right,
                       looking for values different from the current unique value.

Algorithm:
  1. Start 'i' at index 0 (first element is always unique).
  2. Start 'j' at index 1 and scan through the rest of the array.
  3. Whenever nums[j] != nums[i]:
       - Increment 'i' (we found a new unique slot).
       - Copy nums[j] into nums[i] (compact the unique value forward).
  4. When nums[j] == nums[i]:
       - It's a duplicate; just move on (fast pointer advances automatically).
  5. After the loop, 'i' points to the last unique element's index,
     so the new length is (i + 1).

WHY IT WORKS:
-------------
- Because the array is SORTED, all duplicates of the same value are adjacent.
  Therefore, comparing nums[j] with nums[i] is sufficient to detect duplicates.
- Writing to nums[i] OVERWRITES duplicates that would otherwise take up space,
  effectively "compacting" unique values to the front of the array.
- We never need extra memory — the array itself holds the result.

--------------------------------------------------------------------------------
COMPLEXITY ANALYSIS:
--------------------
Time Complexity  : O(N)
                   N = number of elements in the array.
                   The fast pointer 'j' traverses each element exactly ONCE.
                   The slow pointer 'i' only moves forward when a unique value
                   is found, so total work is linear.

Space Complexity : O(1)
                   No extra data structures are allocated.
                   Only the two integer pointers ('i' and 'j') are used.
                   The operation is truly IN-PLACE.

--------------------------------------------------------------------------------
DRY RUN (Example: nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]):
------------------------------------------------------------
Initial: i=0, nums=[0, 0, 1, 1, 1, 2, 2, 3, 3, 4]

j=1: nums[0]=0, nums[1]=0  -> equal, skip.        nums=[0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
j=2: nums[0]=0, nums[2]=1  -> different! i=1, nums[1]=1.   nums=[0, 1, 1, 1, 1, 2, 2, 3, 3, 4]
j=3: nums[1]=1, nums[3]=1  -> equal, skip.        nums=[0, 1, 1, 1, 1, 2, 2, 3, 3, 4]
j=4: nums[1]=1, nums[4]=1  -> equal, skip.        nums=[0, 1, 1, 1, 1, 2, 2, 3, 3, 4]
j=5: nums[1]=1, nums[5]=2  -> different! i=2, nums[2]=2.   nums=[0, 1, 2, 1, 1, 2, 2, 3, 3, 4]
j=6: nums[2]=2, nums[6]=2  -> equal, skip.        nums=[0, 1, 2, 1, 1, 2, 2, 3, 3, 4]
j=7: nums[2]=2, nums[7]=3  -> different! i=3, nums[3]=3.   nums=[0, 1, 2, 3, 1, 2, 2, 3, 3, 4]
j=8: nums[3]=3, nums[8]=3  -> equal, skip.        nums=[0, 1, 2, 3, 1, 2, 2, 3, 3, 4]
j=9: nums[3]=3, nums[9]=4  -> different! i=4, nums[4]=4.   nums=[0, 1, 2, 3, 4, 2, 2, 3, 3, 4]

Loop ends. Return i+1 = 5.
Result: nums = [0, 1, 2, 3, 4, _, _, _, _, _], length = 5.  ✅

--------------------------------------------------------------------------------
EDGE CASES HANDLED:
-------------------
- Empty array (length 0)       -> loop doesn't run, returns 1 (NOTE: for truly
                                  empty arrays, this code would return 1,
                                  which is a subtle bug — see note below).
- Single element [5]           -> returns 1.
- All duplicates [2, 2, 2]     -> returns 1.
- All unique [1, 2, 3, 4]      -> returns 4 (i ends at 3, returns 4).
- Mixed duplicates             -> handled correctly by the two-pointer logic.

--------------------------------------------------------------------------------
IMPORTANT NOTE / POTENTIAL BUG:
-------------------------------
If 'nums' is EMPTY (length 0), the code returns (i + 1) = 1, which is WRONG —
the correct answer for an empty array should be 0.

To fix this, add a guard at the start:

    if (nums.length == 0) return 0;

This edge case is typically not tested in LeetCode's "Remove Duplicates from
Sorted Array" problem (constraints guarantee length >= 1), but it's good
practice to guard against it in production code.

--------------------------------------------------------------------------------
WHY THIS SOLUTION IS OPTIMAL:
-----------------------------
- Achieves the theoretical minimum time complexity of O(N) — you must examine
  every element at least once to know if it's unique.
- Uses O(1) extra space — no HashSet, no ArrayList, no copying.
- Single pass through the array — no nested loops or backtracking.
- Preserves the original relative order of unique elements, as required.

================================================================================
*/