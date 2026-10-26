package ghoti.maedjyuk.app.aoc2015

import kotlin.math.max

class Day22(
    input: String,
) {
    private val data = input

    private data class Spell(
        val name: String,
        val cost: Int,
        val damage: Int,
        val armor: Int,
        val heal: Int,
        val mana: Int,
        val turns: Int,
    )

    private val spells =
        listOf(
            Spell("Magic Missile", 53, 4, 0, 0, 0, 1),
            Spell("Drain", 73, 2, 0, 2, 0, 1),
            Spell("Shield", 113, 0, 7, 0, 0, 6),
            Spell("Poison", 173, 3, 0, 0, 0, 6),
            Spell("Recharge", 229, 0, 0, 0, 101, 5),
        )

    private data class BattleState(
        val playerHP: Int,
        val playerMana: Int,
        val playerArmor: Int,
        val bossHP: Int,
        val bossDamage: Int,
        val manaSpent: Int,
        val activeEffects: List<Spell>,
    )

    private fun BattleState.isBattleFinished(): Boolean = bossHP <= 0 || playerHP <= 0

    private fun BattleState.getAvailableSpells(): List<Spell> =
        if (isBattleFinished()) {
            emptyList()
        } else {
            spells.filter { spell ->
                val active = activeEffects.find { activeSpell -> activeSpell.name == spell.name }
                (playerMana >= spell.cost) && (active == null || active.turns == 1)
            }
        }

    private fun BattleState.enactEffects(): BattleState {
        if (isBattleFinished()) return this

        return copy(
            playerMana = playerMana + activeEffects.sumOf { it.mana },
            playerArmor = activeEffects.sumOf { it.armor },
            bossHP = bossHP - activeEffects.sumOf { it.damage },
            activeEffects = activeEffects.map { effect -> effect.copy(turns = effect.turns - 1) }.filter { effect -> effect.turns > 0 },
        )
    }

    private fun BattleState.playerTurn(spell: Spell): BattleState {
        if (isBattleFinished()) return this

        val isSpellEffect = spell.turns > 1

        return copy(
            playerHP = playerHP + if (isSpellEffect) 0 else spell.heal,
            playerMana = playerMana - spell.cost,
            bossHP = bossHP - if (isSpellEffect) 0 else spell.damage,
            manaSpent = manaSpent + spell.cost,
            activeEffects = if (isSpellEffect) activeEffects + spell else activeEffects,
        )
    }

    private fun BattleState.bossTurn(): BattleState {
        if (isBattleFinished()) return this

        return copy(
            playerHP = playerHP - max(bossDamage - playerArmor, 1),
        )
    }

    private fun BattleState.isPlayerWinner(): Boolean = isBattleFinished() && playerHP > 0

    private fun minManaSpent(
        battleState: BattleState,
        round: BattleState.(Spell) -> BattleState,
        minMana: MutableSet<Int>,
    ): Int {
        if (battleState.manaSpent > minMana.min()) return Int.MAX_VALUE

        val availableSpells = battleState.getAvailableSpells()
        if (availableSpells.isEmpty()) {
            return if (battleState.isPlayerWinner()) {
                minMana.add(battleState.manaSpent)
                battleState.manaSpent
            } else {
                Int.MAX_VALUE
            }
        }

        return availableSpells
            .map { spell -> battleState.round(spell) }
            .minOf { minManaSpent(it, round, minMana) }
    }

    fun solvePart1(): Int =
        minManaSpent(
            BattleState(
                playerHP = 50,
                playerMana = 500,
                playerArmor = 0,
                bossHP = 58,
                bossDamage = 9,
                manaSpent = 0,
                activeEffects = emptyList(),
            ),
            {
                enactEffects()
                    .playerTurn(it)
                    .enactEffects()
                    .bossTurn()
            },
            mutableSetOf(Int.MAX_VALUE),
        )

    fun solvePart2(): Int =
        minManaSpent(
            BattleState(
                playerHP = 50,
                playerMana = 500,
                playerArmor = 0,
                bossHP = 58,
                bossDamage = 9,
                manaSpent = 0,
                activeEffects = emptyList(),
            ),
            {
                copy(playerHP = playerHP - 1)
                    .enactEffects()
                    .playerTurn(it)
                    .enactEffects()
                    .bossTurn()
            },
            mutableSetOf(Int.MAX_VALUE),
        )
}
