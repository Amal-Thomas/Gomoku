package learn.gomoku;

import learn.gomoku.game.Gomoku;
import learn.gomoku.game.Result;
import learn.gomoku.game.Stone;
import learn.gomoku.players.HumanPlayer;
import learn.gomoku.players.Player;
import learn.gomoku.players.RandomPlayer;

import java.util.List;
import java.util.Scanner;

public class GameController {
    // Fields

    // Methods
    /**
     * Method Name: run
     * Method Output: none
     * Method Input: none
     * Explanation: This method orchestrates the execution of the game. It follows these steps:
     *  1. Calls the setup method to initialize the game.
     *  2. Prints the initial state of the game board using the printBoard method.
     *  3. Enters a loop where the game is played until it is over:
     *      a. Calls the play method, allowing the player to make moves or the computer to generate moves.
     *      b. Checks if the game is over using the isOver method.
     *  4. Prints a newline and the game result message.
     *  5. Asks the player if they want to play again using the playAgain method and stores the answer.
     *  6. If the player wants to play again, recursively calls the run method to start a new game.
     *  7. If the player decides not to play again, prints a goodbye message.
     */

    /**
     * Method Name: setup
     * Method Output: none
     * Method Input: none
     * Explanation: This method initializes the Gomoku game by performing the following steps:
     *  1. Creates a new char array to represent the game board with dimensions WIDTH x WIDTH.
     *  2. Prints a welcome message to the console.
     *  3. Asks for the name of Player 1 and sets it if Player 1 is a human player.
     *  4. Asks for the name of Player 2 and sets it if Player 2 is a human player.
     *  5. Creates a new Gomoku game instance with the initialized players.
     *  6. Prints a message indicating the randomization of the starting player.
     *  7. Prints a message announcing which player goes first.
     */

    /**
     * Method Name: getPlayer
     * Method Output: Player
     * Method Input: int playerNumber, Scanner console
     * Explanation: This method prompts the user to choose the type of player for a given player number and returns
     * the corresponding player instance. It follows these steps:
     *  1. Initializes a Player variable to null.
     *  2. Enters a do-while loop to repeatedly prompt the user until a valid choice is made.
     *  3. Displays the player number and options to the user:
     *      - 1 for Human Player
     *      - 2 for Random Player
     *  4. Reads the user's choice and creates the corresponding player instance.
     *  5. Marks the choice as valid, and exits the loop.
     *  6. Returns the selected player instance.
     */

    /**
 * Method Name: printBoard
 * Method Output: none
 * Method Input: none
 * Explanation: This method prints the current state of the game board to the console. It follows these steps:
 *  1. Retrieves the list of stones from the game using game.getStones().
 *  2. Iterates through each stone in the list, updating the board array based on stone positions and colors.
 *  3. Prints column numbers at the top of the board for easy reference.
 *  4. Prints each row of the board, indicating 'B' for black stones, 'W' for white stones, and '_' for empty spots.
 *  5. Ensures proper formatting and spacing for a clear and readable board display.
 *  6. This method does not return any value.
 */


    /**
     * Method Name: play
     * Method Output: Result
     * Method Input: Scanner console
     * Explanation: This method represents a player's turn in the Gomoku game. It performs the following steps:
     *  1. Prints a newline and a message indicating whose turn it is.
     *  2. Declares variables for row, column, and a Stone instance.
     *  3. If the current player is a HumanPlayer, prompts the user to enter a row and column and creates a Stone.
     *  4. If the current player is not a HumanPlayer, generates a move using generateMove and creates a Stone.
     *  5. Places the Stone on the game board and updates the game result.
     *  6. If the placement is unsuccessful, prints an error message.
     *  7. Prints the current state of the game board.
     *  8. Returns the result of the player's move.
     */

    /**
     * Method Name: readRequiredString
     * Method Output: String
     * Method Input: String message
     * Explanation: This method prompts the user with a message until a non-empty, non-whitespace string is entered.
     * It performs the following steps:
     *  1. Declares variables for the result string and a version without whitespaces.
     *  2. Enters a do-while loop to repeatedly prompt the user until a non-empty string is entered.
     *  3. Prints the provided message to the console and reads the user's input.
     *  4. Iterates through the characters of the input, excluding whitespaces, to build a version without whitespaces.
     *  5. Checks if the resulting string without whitespaces is empty.
     *  6. If the string is empty, repeats the loop. Otherwise, exits the loop and returns the original result.
     */
    /**
     * Method Name: playAgain
     * Method Output: boolean
     * Method Input: None
     * Explanation: This method prompts the user to play again and returns true if the answer is 'y' (case-insensitive).
     * It performs the following steps:
     *  1. Prints a newline.
     *  2. Uses the readRequiredString method to prompt the user with the message "Play Again? [y/n]: ".
     *  3. Prints an additional newline.
     *  4. Returns true if the answer (ignoring case) is 'y', indicating the user wants to play again; otherwise, returns false.
     */

}
