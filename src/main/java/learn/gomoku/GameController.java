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
    Scanner console = new Scanner(System.in);
    char[][] board;
    Gomoku game;
    Result result;

    // Methods

    /**
     * Method Name: run
     * Method Output: none
     * Method Input: none
     * Explanation: This method orchestrates the execution of the game. It follows these steps:
     * 1. Calls the setup method to initialize the game.
     * 2. Prints the initial state of the game board using the printBoard method.
     * 3. Enters a loop where the game is played until it is over:
     * a. Calls the play method, allowing the player to make moves or the computer to generate moves.
     * b. Checks if the game is over using the isOver method.
     * 4. Prints a newline and the game result message.
     * 5. Asks the player if they want to play again using the playAgain method and stores the answer.
     * 6. If the player wants to play again, recursively calls the run method to start a new game.
     * 7. If the player decides not to play again, prints a goodbye message.
     */
    public void run() {
        setup(); //Initialize the game
        printBoard(); //Prints the initial state of the game board
        do { //Gameplay loop
            result = play(console); //Allows the player or computer to make or generate moves respectively
        } while (!game.isOver()); //Loop terminates when the game is over
        System.out.printf("\n%s\n", result.getMessage()); //Prints the game result
        boolean newGame = playAgain(); //Ask the player is they want to play again i.e., start a new game
        if (newGame) { //Recursive call to start a new game
            run();
        } else { //Print a goodbye message
            System.out.println("Good Bye! Thanks for playing the game!\n");
        }
    }

    /**
     * Method Name: setup
     * Method Output: none
     * Method Input: none
     * Explanation: This method initializes the Gomoku game by performing the following steps:
     * 1. Creates a new char array to represent the game board with dimensions WIDTH x WIDTH.
     * 2. Prints a welcome message to the console.
     * 3. Asks for the name of Player 1 and sets it if Player 1 is a human player.
     * 4. Asks for the name of Player 2 and sets it if Player 2 is a human player.
     * 5. Creates a new Gomoku game instance with the initialized players.
     * 6. Prints a message indicating the randomization of the starting player.
     * 7. Prints a message announcing which player goes first.
     */
    public void setup() {
        board = new char[Gomoku.WIDTH][Gomoku.WIDTH]; //Represents the game board with dimensions WIDTH x WIDTH
        String playerName = null; //String to store the player name for a human player

        System.out.print("Welcome to Gomoku\n");
        System.out.print("=================\n");

        Player playerOne = getPlayer(1, console); //Asks the user to select the type of player one
        if (playerOne.getClass() == HumanPlayer.class) { //Sets the name of player one if it is a human player
            System.out.print("Player 1, enter your name: ");
            playerName = console.nextLine();
            playerOne.setName(playerName);
        }
        Player playerTwo = getPlayer(2, console); //Asks the user to select the type of player two
        if (playerTwo.getClass() == HumanPlayer.class) { //Sets the name of player one if it is a human player
            System.out.print("Player 2, enter your name: ");
            playerName = console.nextLine();
            playerTwo.setName(playerName);
        }

        game = new Gomoku(playerOne, playerTwo); //Creates a new Gomoku game instance with the initialized players
        System.out.print("\n(Randomizing)\n");
        System.out.printf("\n%s goes first.\n", game.getCurrent().getName());
    }

    /**
     * Method Name: getPlayer
     * Method Output: Player
     * Method Input: int playerNumber, Scanner console
     * Explanation: This method prompts the user to choose the type of player for a given player number and returns
     * the corresponding player instance. It follows these steps:
     * 1. Initializes a Player variable to null.
     * 2. Enters a do-while loop to repeatedly prompt the user until a valid choice is made.
     * 3. Displays the player number and options to the user:
     * - 1 for Human Player
     * - 2 for Random Player
     * 4. Reads the user's choice and creates the corresponding player instance.
     * 5. Marks the choice as valid, and exits the loop.
     * 6. Returns the selected player instance.
     */
    public Player getPlayer(int playerNumber, Scanner console) {
        Player player = null;
        int choice = 0;
        boolean isSuccess = false;
        do { //Repeatedly prompt the user until a valid choice is made
            System.out.printf("\nPlayer %d is:\n", playerNumber);
            System.out.print("1. Human\n");
            System.out.print("2. Random Player\n");
            System.out.print("Select [1-2]: ");
            choice = Integer.parseInt(console.nextLine()); //Retrieves the user choice
            System.out.print("\n");
            if (choice == 1) { //Player is Human
                player = new HumanPlayer();
                isSuccess = true;
            } else if (choice == 2) { //Player is Random Player
                player = new RandomPlayer();
                isSuccess = true;
            } else { //Restarts the Setup process if the user fails to enter either 1 or 2
                System.out.print("Error! Enter either 1 or 2\n");
            }
        } while (!isSuccess); //Check if the type of player is successfully chosen
        return player;
    }

    /**
     * Method Name: printBoard
     * Method Output: none
     * Method Input: none
     * Explanation: This method prints the current state of the game board to the console. It follows these steps:
     * 1. Retrieves the list of stones from the game using game.getStones().
     * 2. Iterates through each stone in the list, updating the board array based on stone positions and colors.
     * 3. Prints column numbers at the top of the board for easy reference.
     * 4. Prints each row of the board, indicating 'B' for black stones, 'W' for white stones, and '_' for empty spots.
     * 5. Ensures proper formatting and spacing for a clear and readable board display.
     * 6. This method does not return any value.
     */
    public void printBoard() {
        List<Stone> stones = game.getStones(); //Retrieves the list of stones from the game
        for (Stone stone : stones) { //Update the board array based on stone positions and colors
            board[stone.getRow()][stone.getColumn()] = stone.isBlack() ? 'B' : 'W';
        }
        System.out.print("  "); //Prints column numbers at the top of the board
        for (int i = 0; i < Gomoku.WIDTH; i++) {
            System.out.printf(" %02d", i + 1);
        }
        System.out.print("\n");
        for (int i = 0; i < Gomoku.WIDTH; i++) {
            System.out.printf("%02d", i + 1); //Prints row numbers to the left of the board
            for (int j = 0; j < Gomoku.WIDTH; j++) {
                switch (board[i][j]) {
                    case 'B':
                    case 'W':
                        System.out.printf("  %c", board[i][j]);
                        break;
                    default: //Prints '_' for empty spots in the board array
                        System.out.print("  _");
                }
            }
            System.out.print("\n");
        }
    }


    /**
     * Method Name: play
     * Method Output: Result
     * Method Input: Scanner console
     * Explanation: This method represents a player's turn in the Gomoku game. It performs the following steps:
     * 1. Prints a newline and a message indicating whose turn it is.
     * 2. Declares variables for row, column, and a Stone instance.
     * 3. If the current player is a HumanPlayer, prompts the user to enter a row and column and creates a Stone.
     * 4. If the current player is not a HumanPlayer, generates a move using generateMove and creates a Stone.
     * 5. Places the Stone on the game board and updates the game result.
     * 6. If the placement is unsuccessful, prints an error message.
     * 7. Prints the current state of the game board.
     * 8. Returns the result of the player's move.
     */
    public Result play(Scanner console) {
        System.out.printf("\n%s's Turn\n", game.getCurrent().getName()); //Indicates whose turn it is
        Stone stone = game.getCurrent().generateMove(game.getStones()); //Random players generate moves while a human player returns null
        if (stone == null) { //A Human player cannot generate moves
            System.out.print("Enter a row: ");
            int row = Integer.parseInt(console.nextLine());
            System.out.print("Enter a column: ");
            int column = Integer.parseInt(console.nextLine());
            stone = new Stone(row-1, column-1, game.isBlacksTurn()); //With the user's help, creates a human player move
        }
        Result result = game.place(stone); //Places the stone only if it is a valid move
        if (!result.isSuccess()) { //Print the message if the move is invalid
            System.out.printf("\n[Err]: %s\n",result.getMessage());
        }
        System.out.print("\n");
        printBoard(); //Prints the current state of the game board
        return result;
    }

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
    public String readRequiredString(String message) {
        String resultString = "";
        String inputString;
        do { //Repeatedly prompt the user until a non-empty string is entered
            System.out.printf("%s", message);
            inputString = console.nextLine();
            for (int i = 0; i < inputString.length(); i++) {
                //Append each character of the user input string to the result string only if the character is not a whitespace
                resultString += Character.isWhitespace(inputString.charAt(i))? "": inputString.charAt(i);
            }
        } while (resultString.isEmpty()); //Checks if the resulting string without whitespaces is empty
        return resultString;
    }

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
    public boolean playAgain() {
        System.out.print("\n");
        String requiredString = readRequiredString("Play Again? [y/n]: ");
        System.out.print("\n");
        return requiredString.equalsIgnoreCase("y"); //'Y' or 'y' indicates that the player wants to play again
    }

}
