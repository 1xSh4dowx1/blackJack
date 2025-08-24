package game

import model.*
import model.Colors

/**
 * Blackjack game manager with colored output.
 */
class Blackjack(private val players: List<Player>) {

    private val deck = Deck()

    /**
     * Returns the ANSI color for a given player.
     */
    private fun playerColor(player: Player): String = when (player.name) {
        "Player 1" -> Colors.GREEN
        "Player 2" -> Colors.RED
        "Computer" -> Colors.YELLOW
        else -> Colors.RESET
    }

    fun play() {
        println("\n=== Blackjack Simplified ===")

        // Clear hands for a new round
        players.forEach { it.clearHand() }

        // Initial deal: 2 cards each
        repeat(2) { players.forEach { it.draw(deck) } }

        // Show initial hands
        players.forEachIndexed { index, player ->
            if (index == 1 && player is ComputerPlayer) {
                println("${playerColor(player)}${player.name}${Colors.RESET} shows: ${player.cards().firstOrNull()}")
            } else {
                println("${playerColor(player)}${player.name}${Colors.RESET}'s hand: ${player.cards()} -> score ${player.score()}")
            }
        }

        // Player 1 turn
        val player1 = players[0]
        runTurn(player1)

        // Opponent turn
        val opponent = players[1]
        println("\n-- ${playerColor(opponent)}${opponent.name}${Colors.RESET}'s turn --")
        if (opponent is ComputerPlayer) {
            println("${playerColor(opponent)}${opponent.name}${Colors.RESET} reveals hidden card: ${opponent.cards()[1]}")
            println("${playerColor(opponent)}${opponent.name}${Colors.RESET}'s hand: ${opponent.cards()} -> score ${opponent.score()}")
            val targetScore = player1.score()
            while (!opponent.isBusted() && opponent.score() < targetScore && opponent.wantsToDraw(targetScore)) {
                val c = opponent.draw(deck)
                println("${playerColor(opponent)}${opponent.name}${Colors.RESET} draws $c -> score now ${opponent.score()}")
            }
            println(if (opponent.isBusted())
                "${playerColor(opponent)}${opponent.name}${Colors.RESET} busts with ${opponent.score()}"
            else
                "${playerColor(opponent)}${opponent.name}${Colors.RESET} stands with ${opponent.score()}"
            )
        } else {
            runTurn(opponent, visibleOpponentUpCard = player1.cards().firstOrNull())
        }

        // Determine winner
        determineWinner()
    }

    private fun runTurn(player: Player, visibleOpponentUpCard: Card? = null) {
        println("\n-- ${playerColor(player)}${player.name}${Colors.RESET}'s turn --")
        println("${playerColor(player)}${player.name}${Colors.RESET}'s hand: ${player.cards()} -> score ${player.score()}")

        while (!player.isBusted() && player.wantsToDraw(visibleOpponentUpCard)) {
            val c = player.draw(deck)
            println("${playerColor(player)}${player.name}${Colors.RESET} draws $c -> score now ${player.score()}")
        }

        println(if (player.isBusted())
            "${playerColor(player)}${player.name}${Colors.RESET} busts with ${player.score()}"
        else
            "${playerColor(player)}${player.name}${Colors.RESET} stands with ${player.score()}"
        )
    }

    private fun determineWinner() {
        val validPlayers = players.filter { !it.isBusted() }
        if (validPlayers.isEmpty()) {
            println("Everyone busted! No winners 😅")
            return
        }
        val winner = validPlayers.maxByOrNull { it.score() }
        println("\n>>> Winner: ${playerColor(winner!!)}${winner.name}${Colors.RESET} with ${winner.score()} points! 🏆")
    }
}
