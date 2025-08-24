package model

/**
 * Represents a single card.
 */
data class Card(val rank: String, val suit: String) {
    val value: Int
        get() = when(rank) {
            "A" -> 11
            "K", "Q", "J" -> 10
            else -> rank.toIntOrNull() ?: 0
        }

    override fun toString(): String = "$rank$suit"
}
