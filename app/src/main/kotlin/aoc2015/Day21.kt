package ghoti.maedjyuk.app.aoc2015

import kotlin.math.max

class Day21(
    input: String,
) {
    private data class Character(
        val name: String,
        val health: Int,
        val damage: Int,
        val armor: Int,
    )

    private val player = Character("player", 100, 0, 0)

    private val enemy =
        input
            .lines()
            .map { line -> line.substringAfter(": ").toInt() }
            .let { stats -> Character("enemy", stats[0], stats[1], stats[2]) }

    // Returns an updated defender character
    private fun Character.attack(defender: Character): Character =
        defender.copy(health = defender.health - (max(damage - defender.armor, 1)))

    private data class Item(
        val cost: Int,
        val damage: Int,
        val armor: Int,
    )

    private val weapons =
        listOf(
            Item(8, 4, 0),
            Item(10, 5, 0),
            Item(25, 6, 0),
            Item(40, 7, 0),
            Item(74, 8, 0),
        )

    private val armor =
        listOf(
            Item(13, 0, 1),
            Item(31, 0, 2),
            Item(53, 0, 3),
            Item(75, 0, 4),
            Item(102, 0, 5),
        )

    private val rings =
        listOf(
            Item(25, 1, 0),
            Item(50, 2, 0),
            Item(100, 3, 0),
            Item(20, 0, 1),
            Item(40, 0, 2),
            Item(80, 0, 3),
        )

    private fun getItemCombos(): List<Set<Item>> {
        val weaponSets = weapons.map { setOf(it) }
        val weaponArmorSets = weaponSets.flatMap { weaponSet -> armor.map { weaponSet + it } }
        val weapon1RingSets = weaponSets.flatMap { weaponSet -> rings.map { weaponSet + it } }
        val weapon2RingSets = weapon1RingSets.flatMap { weapon1RingSet -> rings.map { weapon1RingSet + it } }
        val weaponArmor1RingSets = weaponArmorSets.flatMap { weaponArmorSet -> rings.map { weaponArmorSet + it } }
        val weaponArmor2RingSets = weaponArmor1RingSets.flatMap { weaponArmor1RingSet -> rings.map { weaponArmor1RingSet + it } }
        return weaponSets + weaponArmorSets + weapon1RingSets + weapon2RingSets + weaponArmor1RingSets + weaponArmor2RingSets
    }

    private fun Character.equip(items: Collection<Item>): Character =
        copy(
            damage = player.damage + items.sumOf { item -> item.damage },
            armor = player.armor + items.sumOf { item -> item.armor },
        )

    private fun getWinner(
        p1: Character,
        p2: Character,
    ): Character =
        generateSequence(p1 to p2) { (attacker, defender) -> attacker.attack(defender) to attacker }
            .first { (p1, p2) -> p1.health <= 0 || p2.health <= 0 }
            .let { (p1, p2) -> if (p1.health <= 0) p2 else p1 }

    fun solvePart1(): Int =
        getItemCombos()
            .minOf { itemSet ->
                val newPlayer = player.equip(itemSet)
                val winner = getWinner(newPlayer, enemy)

                if (winner.name == player.name) itemSet.sumOf { item -> item.cost } else Int.MAX_VALUE
            }

    fun solvePart2(): Int =
        getItemCombos()
            .maxOf { itemSet ->
                val newPlayer = player.equip(itemSet)
                val winner = getWinner(newPlayer, enemy)

                if (winner.name == enemy.name) itemSet.sumOf { item -> item.cost } else Int.MIN_VALUE
            }
}
