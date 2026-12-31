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
