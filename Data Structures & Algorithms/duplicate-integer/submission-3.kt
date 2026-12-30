class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        var hset = hashSetOf<Int>()
        for(i in nums) {
            if(hset.contains(i))
                return true
            hset.add(i)
        }
        return false
    }
}
