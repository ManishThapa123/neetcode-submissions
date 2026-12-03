class Solution {
  fun findItinerary(tickets: List<List<String>>): List<String> {
  // from -> destinations, smallest name first
  val flightsFrom = HashMap<String, PriorityQueue<String>>()
  for ((from, to) in tickets) {
    flightsFrom.getOrPut(from) { PriorityQueue() }.add(to)
  }
  val route = ArrayList<String>()

  fun visit(airport: String) {
    val destinations = flightsFrom[airport]
    while (destinations != null && destinations.isNotEmpty()) {
      visit(destinations.poll())
    }
    route.add(airport)         // added when stuck = post-order
  }

  visit("JFK")
  route.reverse()
  return route
}
}
