class Solution {
fun findItinerary(tickets: List<List<String>>): List<String> {
val graph = HashMap<String, PriorityQueue<String>>()
for (ticket in tickets) {
    val from = ticket[0]
    val to = ticket[1]

    if (graph[from] == null) {
        graph[from] = PriorityQueue()
    }
    graph[from]!!.add(to)
}
val routes = mutableListOf<String>()

fun visit (airport: String) {
val destinations = graph[airport]

while (destinations != null && destinations.isNotEmpty()) {
val next = destinations.poll()
visit(next)
}
routes.add(airport)
}

visit("JFK")
routes.reverse()
return routes
}
}