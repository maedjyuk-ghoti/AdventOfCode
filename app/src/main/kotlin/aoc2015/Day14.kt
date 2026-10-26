package ghoti.maedjyuk.app.aoc2015

class Day14(
    input: String,
) {
    private data class Reindeer(
        val name: String,
        val flySpeed: Int,
        val flyTime: Int,
        val restTime: Int,
    )

    private data class ReindeerState(
        val isFlying: Boolean,
        val distance: Int,
        val countDown: Int,
    )

    private val data =
        input
            .lines()
            .map { line ->
                val reindeer =
                    Reindeer(
                        name = line.substringBefore(" "),
                        flySpeed = line.substringAfter("can fly ").substringBefore(" ").toInt(),
                        flyTime = line.substringAfter("for ").substringBefore(" ").toInt(),
                        restTime = line.substringBeforeLast(" ").substringAfterLast(" ").toInt(),
                    )
                val state = ReindeerState(false, 0, 0)
                reindeer to state
            }

    private fun advance(
        reindeer: Reindeer,
        state: ReindeerState,
    ): ReindeerState {
        val cd = state.countDown - 1

        val changeState = (cd <= 0)

        val newIsFlying =
            if (changeState) {
                !state.isFlying
            } else {
                state.isFlying
            }

        val distanceTraveled =
            when (newIsFlying) {
                true -> reindeer.flySpeed
                false -> 0
            } + state.distance

        val countDown =
            if (changeState) {
                if (newIsFlying) {
                    reindeer.flyTime
                } else {
                    reindeer.restTime
                }
            } else {
                cd
            }

        return ReindeerState(
            distance = distanceTraveled,
            isFlying = newIsFlying,
            countDown = countDown,
        )
    }

    fun solvePart1(): Int =
        generateSequence(data) { allReindeer -> allReindeer.map { (reindeer, state) -> reindeer to advance(reindeer, state) } }
            .drop(1)
            .take(2503)
            .last()
            .also(::println)
            .maxOf { it.second.distance }

    fun solvePart2(): Int {
        val scores = mutableMapOf<String, Int>()

        generateSequence(data) { allReindeer -> allReindeer.map { (reindeer, state) -> reindeer to advance(reindeer, state) } }
            .drop(1)
            .onEach { allReindeer ->
                val maxDistance = allReindeer.maxOf { it.second.distance }
                val leadingReindeer = allReindeer.filter { it.second.distance == maxDistance }
                leadingReindeer.forEach { (reindeer, _) ->
                    scores[reindeer.name] = scores.getOrDefault(reindeer.name, 0) + 1
                }
            }.take(2503)
            .last()

        return scores.maxOf { it.value }
    }
}
