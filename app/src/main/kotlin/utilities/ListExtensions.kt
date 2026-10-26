package ghoti.maedjyuk.app.utilities

import kotlin.collections.plus

fun <T> List<T>.cartesianProduct(other: List<T>): List<Pair<T, T>> =
    this.flatMap { a ->
        other.map { b ->
            a to b
        }
    }

operator fun <T> List<List<T>>.get(at: Point2D): T? = getOrNull(at.y)?.getOrNull(at.x)

operator fun List<CharArray>.get(at: Point2D): Char = this[at.y][at.x]

operator fun List<CharArray>.set(
    at: Point2D,
    c: Char,
) {
    this[at.y][at.x] = c
}

fun List<CharArray>.findAll(target: Char): List<Point2D> =
    flatMapIndexed { y, row ->
        row.mapIndexed { x, c ->
            if (c == target) Point2D(x, y) else null
        }
    }.filterNotNull()

operator fun <T> List<MutableList<T>>.set(
    at: Point2D,
    v: T,
) {
    this[at.y][at.x] = v
}

fun <T> Collection<T>.combinations(): Set<Set<T>> =
    if (isEmpty()) {
        setOf(emptySet())
    } else {
        drop(1)
            .combinations()
            .let { powerSetRest -> powerSetRest + powerSetRest.map { it + first() } }
    }
