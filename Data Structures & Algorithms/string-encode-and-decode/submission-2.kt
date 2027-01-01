class Solution {

    fun encode(strs: List<String>): String {
        val res = StringBuilder()
        for(str in strs) {
            res.append(str.length)
            res.append(';')
            res.append(str)
        }

        return res.toString()
    }

    fun decode(str: String): List<String> {
        val res = mutableListOf<String>()
        var i = 0
        while(i < str.length) {
            val p = getStrLength(i, str)
            res.add(str.substring(p.second + 1, p.second + 1 + p.first))
            i = p.second + 1 + p.first
        }

        return res
    }

    private fun getStrLength(i: Int, str: String): Pair<Int,Int> {
        var len = 0
        var index = i
        while(str[index] != ';') {
            len = (len * 10) + (str[index] - '0')
            index++
        }
        return Pair(len, index)
    }
}

// Time/Space Complexity : O(m + n), m is total lenth of all strings, n is number of Strings
