package ghoti.maedjyuk.app.utilities

import kotlin.math.max
import kotlin.math.min

class Rectangle(
    val x: IntRange,
    val y: IntRange,
) {
    val area = x.size().toLong() * y.size()
    val topLeft: Point2D = Point2D(x.first, y.first)
    val topRight: Point2D = Point2D(x.last, y.first)
    val bottomRight: Point2D = Point2D(x.last, y.last)
    val bottomLeft: Point2D = Point2D(x.first, y.last)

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
            topLeft,
            topRight,
            bottomRight,
            bottomLeft,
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

        fun of(dblist: List<List<*>>): Rectangle = Rectangle(dblist.indices, dblist.first().indices)
    }
}
