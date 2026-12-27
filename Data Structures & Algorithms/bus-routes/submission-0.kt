
   class Solution {
    fun numBusesToDestination(routes: Array<IntArray>, source: Int, target: Int): Int {
        if (source == target) return 0

        val busesAtStop = HashMap<Int, MutableList<Int>>()
        for (busIndex in routes.indices){
            for (stop in routes[busIndex]){
                if (busesAtStop[stop] == null){
                    busesAtStop[stop] = mutableListOf()
                }
                busesAtStop[stop]!!.add(busIndex)
            }
        }

        val visitedStops = HashSet<Int>()
        val visitedBuses = BooleanArray(routes.size)
        val queue = ArrayDeque<Int>()
        queue.add(source)
        visitedStops.add(source)
        var busesTaken = 0

        while(queue.isNotEmpty()){
            busesTaken++
            for(i in 0 until queue.size){
                val stop = queue.removeFirst()
                for (bus in busesAtStop[stop] ?: emptyList()) {
                    if (visitedBuses[bus]) continue
                    visitedBuses[bus] = true
                    for (nextStop in routes[bus]) {
                        if (nextStop == target) return busesTaken
                        if (visitedStops.add(nextStop)) queue.add(nextStop)
                    }
                }
            
        }
        }
return -1
   }
   }
