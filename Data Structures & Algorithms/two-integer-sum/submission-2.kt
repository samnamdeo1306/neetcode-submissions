class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val map = hashMapOf<Int, Int>()

        for((index, i) in nums.withIndex()) {
            val compIndex = map[target - i];
            if(compIndex != null)
                return intArrayOf(compIndex, index)
            map[i] = index
        }

        return intArrayOf()
    }
}

// Time Complexity : O(n) as it will traverse the array only once
// Space Complexity : O(n) as we need auxilliary space for the map which will at max store n-1 entries as per the problem description.
// Lookup comes before the insert because the problem explicity mentions i != j