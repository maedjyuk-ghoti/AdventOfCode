package ghoti.maedjyuk.app.utilities

import kotlin.math.max
import kotlin.math.min

class Rectangle(
    val x: IntRange,
    val y: IntRange,
) {
    val area = x.size().toLong() * y.size()

    fun overlaps(other: Rectangle): Boolean = x.overlaps(other.x) && y.overlaps(other.y)

    fun inner(): Rectangle =
        Rectangle(
            (x.first + 1) until x.last,
            (y.first + 1) until y.last,
        )

    fun points(): List<Point2D> = x.flatMap { x -> y.map { y -> Point2D(x, y) } }

    fun contains(point: Point2D): Boolean = point.x in x && point.y in y

    fun corners(): List<Point2D> =
        listOf(
            Point2D(x.first, y.first),
            Point2D(x.last - 1, y.first),
            Point2D(x.first, y.last - 1),
            Point2D(x.last - 1, y.last - 1),
        )

    companion object {
        fun of(
            a: Point2D,
            b: Point2D,
        ): Rectangle =
            Rectangle(
                min(a.x, b.x)..max(a.x, b.x),
                min(a.y, b.y)..max(a.y, b.y),
            )
    }
}
