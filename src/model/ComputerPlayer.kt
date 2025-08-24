package model

/**
 * ComputerPlayer represents an AI opponent in Blackjack.
 *
 * This version is smarter than a standard dealer:
 * - It will not risk drawing if already winning or tying the opponent.
 */
class ComputerPlayer(name: String) : Player(name) {

    /**
     * Decides if the computer should draw a new card.
     *
     * @param opponentScore the final score of the opponent (after their turn).
     * @return true if the computer should draw, false otherwise.
     */
    fun wantsToDraw(opponentScore: Int): Boolean {
        val myScore = score()

        // If already bust, cannot draw
        if (isBusted()) return false

        // Otherwise, follow dealer rule: draw if less than the opponent
        return (opponentScore in myScore..21)
    }
}
