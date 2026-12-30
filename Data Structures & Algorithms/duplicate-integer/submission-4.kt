class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        var hset = hashSetOf<Int>()
        for(i in nums) {
            if(i in hset)
                return true
            hset.add(i)
        }
        return false
    }
}
