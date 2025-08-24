package model

/**
 * Human-controlled player. Asks on the console whether to hit or stand.
 */
class HumanPlayer(name: String) : Player(name) {

    /**
     * Prompts the user on the console. Accepts: y / n.
     *
     * @param visibleOpponentUpCard the opponent's face-up card (can help a human decide).
     */
    override fun wantsToDraw(visibleOpponentUpCard: Card?): Boolean {
        while (true) {
            println("$name, do you want to HIT (y) or STAND (n)?")
            val ans = readlnOrNull()?.trim()?.lowercase()
            when (ans) {
                "y" -> return true
                "n" -> return false
                else -> println("Please type 'y' or 'n'.")
            }
        }
    }
}
