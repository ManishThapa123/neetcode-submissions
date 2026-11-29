class Solution {
    fun findTargetSumWays(nums: IntArray, target: Int): Int {
        var waysByScore = HashMap<Int, Int>()
        waysByScore[0] = 1                                   

        for (num in nums) {                                  
            val nextWaysByScore = HashMap<Int, Int>()        

            for ((score, ways) in waysByScore) {             
                val plusScore = score + num                 
                nextWaysByScore[plusScore] = (nextWaysByScore[plusScore] ?: 0) + ways

                val minusScore = score - num                
                nextWaysByScore[minusScore] = (nextWaysByScore[minusScore] ?: 0) + ways
            }

            waysByScore = nextWaysByScore                 
        }

        return waysByScore[target] ?: 0                 
    }
}