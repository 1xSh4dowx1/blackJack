package model

/**
 * Base class for any Blackjack participant.
 *
 * Holds the hand and provides scoring that treats Aces dynamically:
 * Start by counting all Aces as 11, then downgrade as many Aces to 1
 * as necessary to avoid busting (subtract 10 per Ace while total > 21).
 */
open class Player(val name: String) {
    private val hand: MutableList<Card> = mutableListOf()

    /**
     * Adds one card from the deck to the player's hand.
     *
     * @param deck the deck to draw from.
     * @return the drawn card, or null if the deck is empty.
     */
    fun draw(deck: Deck): Card? {
        val c = deck.draw()
        hand.add(c)
        return c
    }

    /**
     * Computes the best Blackjack score for this hand using dynamic Ace values.
     * Aces are initially 11; while total > 21 and there are Aces counted as 11,
     * reduce total by 10 (i.e., convert an Ace from 11 to 1).
     *
     * @return the optimal score for the current hand.
     */
    fun score(): Int {
        var total = 0
        var aces = 0
        for (c in hand) {
            total += c.value
            if (c.rank == "A") aces++
        }
        // Downgrade Aces from 11 to 1 as needed
        while (total > 21 && aces > 0) {
            total -= 10
            aces--
        }
        return total
    }

    /**
     * @return true if current score exceeds 21.
     */
    fun isBusted(): Boolean = score() > 21

    /**
     * @return true if the initial two-card hand is a natural blackjack (21).
     */
    fun isNaturalBlackjack(): Boolean = hand.size == 2 && score() == 21

    /**
     * Hook for decision-making. Human and computer players override this.
     *
     * @param visibleOpponentUpCard the opponent's visible up card (may be null).
     * @return true if the player wants to draw another card.
     */
    open fun wantsToDraw(visibleOpponentUpCard: Card?): Boolean = false

    /**
     * Renders the hand as string; optionally hides the second card (hole card).
     *
     * @param hideSecond if true and the hand has ≥ 2 cards, the second card is masked.
     * @return a string like: [K♠, ??] or [7♦, 9♥, 3♣]
     */
    fun handString(hideSecond: Boolean = false): String {
        if (hideSecond && hand.size >= 2) {
            val shown = listOf(hand[0].toString(), "??")
            return shown.joinToString(", ", prefix = "[", postfix = "]")
        }
        return hand.joinToString(", ", prefix = "[", postfix = "]")
    }

    /**
     * Exposes read-only copy of hand (for advanced features, if needed).
     */
    fun cards(): List<Card> = hand.toList()

    /**
     * Clears the current hand, preparing the player for a new round.
     */
    fun clearHand() {
        hand.clear()
    }

}
