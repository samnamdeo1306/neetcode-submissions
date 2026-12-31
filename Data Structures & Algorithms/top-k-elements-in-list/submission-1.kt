class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val fmap = hashMapOf<Int, Int>()

        // Count frequency
        for(num in nums) {
            val count = fmap[num]
            if(count != null)
                fmap[num] = count + 1
            else
                fmap[num] = 0
        }

        val pq = PriorityQueue<Int>(compareBy {fmap[it]})

        for(num in fmap.keys) {
            pq.add(num)
            // remove least frequent if size grows beyond k
            if(pq.size > k) {
                pq.poll()
            }
        }

        return pq.toIntArray()
    }
}

// Time Complexity : O(nlogk), where n is total number of elements and k is total distinct elements lesser than sorting which requires nlogn
// Space Complexity : O(n) for frequency map
