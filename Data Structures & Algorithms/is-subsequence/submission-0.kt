class Solution {
    fun isSubsequence(s: String, t: String): Boolean {
        var sIndex = 0
        for (tChar in t){
            if (sIndex < s.length && tChar == s[sIndex]){
                sIndex ++
            }
        }
        return sIndex == s.length
}
}