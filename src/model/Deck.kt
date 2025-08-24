package model

import kotlin.random.Random

/**
 * Standard 52-card deck.
 */
class Deck {
    private val suits = listOf("♠", "♥", "♦", "♣")
    private val ranks = listOf("A","2","3","4","5","6","7","8","9","10","J","Q","K")
    private val cards: MutableList<Card> = mutableListOf()

    init {
        reset()
    }

    /**
     * Shuffle and reset deck.
     */
    fun reset() {
        cards.clear()
        for (suit in suits) {
            for (rank in ranks) {
                cards.add(Card(rank, suit))
            }
        }
        cards.shuffle()
    }

    /**
     * Draw a card from the top.
     */
    fun draw(): Card {
        if (cards.isEmpty()) reset()
        return cards.removeAt(0)
    }
}
