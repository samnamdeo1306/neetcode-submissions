class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        var prod = 1
        var revProd = 1
        val n = nums.size
        val res = IntArray(n)
        val fwd = IntArray(n)
        val rev = IntArray(n)

        for((index, num) in nums.withIndex()) {
            prod *= num
            fwd[index] = prod

            revProd *= nums[n - index - 1]
            rev[n - index - 1] = revProd
        }

        res[0] = rev[1]
        res[n - 1] = fwd[n - 2]
        for(index in 1..<(n - 1)) {
            res[index] = fwd[index - 1] * rev[index + 1]
        }

        return res
    }
}

// Time compexity : O(n)
// Space Complexity : O(n)
