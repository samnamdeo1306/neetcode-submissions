class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val n = nums.size
        val res = IntArray(n)
        
        var prefix = 1
        for (i in 0..<n) {
            res[i] = prefix
            prefix *= nums[i]
        }

        var suffix = 1
        for (i in n - 1 downTo 0) {
            res[i] *= suffix
            suffix *= nums[i]
        }

        return res
    }
}

// Time compexity : O(n)
// Space Complexity : O(1)
