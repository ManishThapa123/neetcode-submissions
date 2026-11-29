class Solution {
   fun merge(intervals: Array<IntArray>): Array<IntArray> {
    val sortedIntervals = intervals.sortedBy{it[0]}
    val mergedIntervals = mutableListOf<IntArray>()
    
    for (interval in sortedIntervals){
        val lastInterval = mergedIntervals.lastOrNull() 
        if (lastInterval == null || interval[0] > lastInterval[1]) {
            mergedIntervals.add(intArrayOf(interval[0], interval[1]))
        } else {
            lastInterval[1] = maxOf(lastInterval[1], interval[1])
        }
    }
    return mergedIntervals.toTypedArray()
}
}