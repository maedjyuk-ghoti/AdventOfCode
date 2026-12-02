package ghoti.maedjyuk.app.aoc2026

class Day02(
    input: String,
) {
    companion object {
        private const val WAYPOINTS = "roygbv"
        private const val STARTING_WAYPOINT = 'r'

        private fun getShiftedPattern(start: Char): String = WAYPOINTS.substringAfter(start) + WAYPOINTS.substringBefore(start) + start
    }

    private val data = input.toList()

    private fun distanceToNext(
        start: Char,
        destination: Char,
    ): Int =
        getShiftedPattern(start)
            .indexOfFirst { it == destination } + 1

    private fun List<Char>.getTravelDistance(): Int =
        fold(0) { distance, nextWaypoint ->
            distance + distanceToNext(WAYPOINTS[distance % WAYPOINTS.count()], nextWaypoint)
        }

    fun solvePart1(): Int = data.getTravelDistance()

    fun solvePart2(): Int =
        data
            .sortedWith { ch1, ch2 ->
                getShiftedPattern(STARTING_WAYPOINT)
                    .indexOf(ch2)
                    .compareTo(getShiftedPattern(STARTING_WAYPOINT).indexOf(ch1))
            }.getTravelDistance()
}
