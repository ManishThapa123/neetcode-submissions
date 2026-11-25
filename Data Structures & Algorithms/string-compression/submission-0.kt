class Solution {
    fun compress(chars: CharArray): Int { //["a","a","b","b","c","c","c"]
// 1. groupStart = 0, writeIndex = 0
// 2. loop index from 1 to size (one extra step for the last group)
// 3. group ended? (array ended OR char different)
// 4. if ended: length, write char, write digits if length > 1
// 5. groupStart = index, and at the end return writeIndex

    var groupStart = 0
    var writeIndex = 0

    for (index in 1..chars.size){
        if (index == chars.size || chars[index] != chars[groupStart]){
            val groupLength = index - groupStart

            chars[writeIndex] = chars[groupStart]
            writeIndex++

            if (groupLength > 1){
                for (digit in groupLength.toString()){
                 chars[writeIndex] = digit
                 writeIndex ++   
                }
            }
            groupStart = index
        }
    }
    return writeIndex
    }
}