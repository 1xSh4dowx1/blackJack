import game.Blackjack
import model.ComputerPlayer
import model.HumanPlayer
import model.Player

fun main() {
    println("Choose game mode:")
    println("1 - Player vs Player")
    println("2 - Player vs Computer")
    val option = readlnOrNull()?.toIntOrNull() ?: 2

    val player1: Player = HumanPlayer("Player 1")
    val opponent: Player = if (option == 1) HumanPlayer("Player 2") else ComputerPlayer("Computer")
    val playerList: List<Player> = listOf(player1, opponent)

    var again: String
    do {
        val game = Blackjack(playerList)
        game.play()

        println("\nDo you want to play again? (y/n)")
        again = readlnOrNull()?.trim()?.lowercase() ?: "n"
    } while (again == "y")

    println("Thanks for playing! Goodbye! 👋")
}
