class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val fmap = hashMapOf<Int, Int>()

        // Count frequency
        for(num in nums) {
            val count = fmap[num]
            if(count != null)
                fmap[num] = count + 1
            else
                fmap[num] = 1
        }

        // creating buckets
        val buckets = Array<MutableList<Int>>(nums.size + 1) { mutableListOf() }
        for ((num, freq) in fmap) {
            buckets[freq].add(num)
        }

        val res = IntArray(k)
        var index = 0
        for(freq in buckets.size - 1 downTo 1) {
            for(num in buckets[freq]) {
                res[index++] = num
                if(index == k)
                    return res
            }
        }

        return res
    }
}

// Time Complexity : O(n), for creating frequency map and then the bucket list
// Space Complexity : O(n) for frequency map and bucket
