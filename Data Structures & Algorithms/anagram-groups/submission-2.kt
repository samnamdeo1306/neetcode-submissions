class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val map = hashMapOf<String, MutableList<String>>()
        for(str in strs) {
            var key = String(str.toCharArray().apply {sort()})
            // if(map.containsKey(key)) {
            //     map.get(key)!!.add(str)
            // } else {
            //     val list = mutableListOf(str)
            //     map.put(key, list)
            // }
            map.getOrPut(key) {mutableListOf()}.add(str)
        }

        return map.values.toList()
    }
}
