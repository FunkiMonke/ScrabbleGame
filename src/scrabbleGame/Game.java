package scrabbleGame;
import java.util.Scanner;

/**
 * A class to represent the Scribble Game - contains main method
 * @author imran
 * @version 1.0
 */

public class Game 
{
	/**
	 * Main method - code starts here
	 */
	public static void main(String[] args)
	{
		Game start = new Game();
		start.startMenu();
	}

	/**
	 * a method to implement a menu - Shows options, and runs a loop until a correct choice is made
	 * gameBoard is initialised here so that the player may load in the previous game's table
	 */
	public void startMenu()
	{
		Scanner s = new Scanner(System.in);
		GameBoard g = new GameBoard();
		System.out.println("Welcome to Scribble! please type the number of option you wish to do:");
		System.out.println("1. Start Game\n2. Load Previous Game\n3. Show Instructions");
		
		int userChoice = 1;
		while (userChoice >= 1 && userChoice <= 3)
		{
			userChoice = s.nextInt();
			switch(userChoice)
			{
				case 1:
					System.out.println("Starting game!");
					gameLoop(g);
					userChoice = 4;
					break;
				case 2:
					g.loadGame("savefile.txt");
					gameLoop(g);
					break;
				case 3:
					System.out.println("Start off by specifying the amount of players and their names!\nThen start off by placing a word in the center of the board.");
					System.out.println("To place words, specify where you want the word to start from, and then if you want it to print Horizontally, or Vertically.");
					System.out.println("The first player to get a score higher than 150 wins!");
					break;
				default:
					System.out.println("you have selected an unavailable option. try again:");
					userChoice = 1;
					break;
			}
		}	
	}
	
	/**
	 * A method to allow the game to loop until a player reaches the winning score, passing turns and incrementing rounds until then
	 * @param g - the gameboard initialised before in startMenu()
	 */
	public void gameLoop(GameBoard g)
	{
		boolean winCondition = false;
		int turn;
		int round = 1;
		int winnerScore = 5000;
		String winnerName = "";
		
		g.setNumPlayers();
		while (winCondition != true)
		{
			boolean exitStatus = false;
			winCondition = false;
			
			
			turn = g.getTurn();
			System.out.println("\nround " + (round));

			for(int i= 0; i < g.getPlayerNum(); i++)
			{
				
				if (exitStatus != true)
				{
					System.out.println("player "+ (i+1)+ ": " + g.getPlayerName() +"'s turn");
					System.out.println("player "+ (i+1)+ ": " + g.getPlayerName() +"'s current score: " + g.getPlayerScore());
					g.display();
					exitStatus = g.placeWord(round);
					if (g.getPlayerScore() >= 150)
					{
						winnerScore = g.getPlayerScore();
						winnerName = g.getPlayerName();
						winCondition = true;
						exitStatus = true;
						break;
					}
					g.setTurn((turn+i+1));
				}
			}
			
			if (exitStatus != true)
			{
				g.setTurn(0);
				round++;
				System.out.println("\nCurrent scores:\n");
				for (int i = 0; i < g.getPlayerNum(); i++)
				{
					System.out.println("player "+ (i+1)+ ": " + g.getPlayerName() +"'s current score: " + g.getPlayerScore());
					g.setTurn(turn+i+1);
				}
				g.setTurn(0);
			}
			
			else
			{
				endGame(winnerName, winnerScore, g);
				break;
			}
		}
	}
	
	
	/**
	 * a method to end the game - takes in the winning player's name and score and the rest of the board to display the other player(s) details too
	 * @param name - winning player's name - String
	 * @param score - winning player's final score - int
	 * @param g - the gameboard that has been used for the current game - used to call methods to get the other player's details
	 */
	public void endGame(String name, int score, GameBoard g)
	{
		System.out.println("\nThe Game is now over!\nOur Winner is.......\n");
		if (score == 5000)
		{
			System.out.println("There was no winner...");
		}
		
		else 
		{
			System.out.println(name + "! With a Score of: " + score); 
		}
		
		g.setTurn(0);
		System.out.println("\nHere are all the scores!\n");
		for (int i = 0; i < g.getPlayerNum(); i++)
		{
			System.out.println("player "+ (i+1)+ ": " + g.getPlayerName() +"'s score: " + g.getPlayerScore());
			g.setTurn(g.getTurn()+1);
		}
		g.setTurn(0);
		return;
	}	
	
	
}











