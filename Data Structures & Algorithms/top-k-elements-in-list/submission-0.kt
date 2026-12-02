class Solution {
  fun topKFrequent(nums: IntArray, k: Int): IntArray {
    // Step 1: count how many times each number appears
    val countOf = HashMap<Int, Int>()
    for (num in nums) {
        countOf[num] = countOf.getOrDefault(num, 0) + 1
    }

    // Step 2: bucket index = frequency, bucket content = numbers with that frequency
    val buckets = Array(nums.size + 1) { mutableListOf<Int>() }
    for ((num, count) in countOf) {
        buckets[count].add(num)
    }

    // Step 3: read from the highest frequency down until we have k numbers
    val result = IntArray(k)
    var filled = 0
    for (frequency in nums.size downTo 1) {
        for (num in buckets[frequency]) {
            result[filled++] = num
            if (filled == k) return result
        }
    }
    return result
}
}
