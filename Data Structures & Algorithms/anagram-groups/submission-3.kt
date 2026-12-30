class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val map = hashMapOf<List<Int>, MutableList<String>>()
        for(str in strs) {
            val fmap = MutableList(26) {0}
            for(c in str.toCharArray()) {
                fmap[c - 'a']++
            }

            map.getOrPut(fmap) {mutableListOf()}.add(str)
        }

        return map.values.toList()
    }
}
