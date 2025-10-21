package scrabbleGame;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * a Class to represent the gameBoard and it's attributes
 * @author imran
 * @version 1.0
 */
public class GameBoard 
{
	//fields
	private String[][] board = new String[15][15];
	private Player players[] = new Player[4];
	private int playerNum;
	private int turn;
	
	//Constructor Class to set the board array, the number of players and the turn counter to default values
	public GameBoard()
	{
		for (int i = 0; i<board.length; i++)
		{
			for(int j = 0; j<board[i].length; j++)
			{
				board[i][j] = "-";
			}
		}
		
		playerNum = 2;
		turn = 0;
	}
	
	/**
	 * a method to get the Current Turn
	 * @return turn - the current turn - int
	 */
	public int getTurn()
	{
		return turn;
	}
	
	/**
	 * a method to set the current turn 
	 * @param t - the value to set the turn counter to (based on the amount of players) - int 
	 */
	public void setTurn(int t)
	{
		turn = t;
	}
	
	/**
	 * a method to get the number of players
	 * @return playerNum - the number of players - int
	 */
	public int getPlayerNum()
	{
		return playerNum;
	}
	
	/**
	 * A method to get the player's score
	 * @return players[turn].getScore() - it checks the array of players and grabs the score of whoever's turn it is - int
	 */
	public int getPlayerScore()
	{
		return players[turn].getScore();
	}
	
	/**
	 * a method to get the player's name
	 * @return players[turn].getName() - it checks the array of players and grabs the name of whoever's turn it is - String
	 */
	public String getPlayerName()
	{
		return players[turn].getName();
	}
	
	/**
	 * a method to display the table to the users
	 */
	public void display()
	{
		int[] nums = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14};
		for(int k = 0; k<nums.length; k++)
		{
			System.out.print("\t" + nums[k]);
		}
		System.out.println();
		for(int i = 0; i < board.length; i++)
		{
			System.out.print(nums[i]);
			for (int j = 0; j < board[i].length; j++)
			{
				System.out.print("\t" + board[i][j]);
			}
			System.out.println();
		}
		System.out.println();
	}
	
	/**
	 * a method to set the amount of players and initialise the players array by setting each player object in the array with a name
	 */
	public void setNumPlayers()
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Number of players! (2-4 players)");
		
		do
		{
			playerNum = s.nextInt();
			if (playerNum <= 4 && playerNum >=2)
			{
				players[0] = new Player();			//...why does this make it work?
				players[0].setName(s.nextLine());	//least it isnt skipping the first one now
				for(int i = 0; i<playerNum; i++)
				{
					System.out.println("Enter Name of Player " + (i+1));
					players[i] = new Player();
					players[i].setName(s.nextLine());
					System.out.println(players[i].getName());
				} 
				
				//System.out.print(players[0].getName() + "\n" +players[1].getName() + "\n" + players[2].getName() + "\n" + players[3].getName());
			}
			
			else
			{
				System.out.println("Error: you have entered an invalid number of players.");
			}
		}
		
		while(playerNum > 4 || playerNum <2);	
	}
	
	/**
	 * a method to place a word on the table, takes in an x and y value, the word, and the operation (placing it horizontal or vertical, or save and quitting)
	 * @param r - the current round - int
	 * @return true if the game shall stop at this point, false if it shall continue
	 */
	public boolean placeWord(int r)
	{
		Scanner s = new Scanner(System.in);
		int xVal;
		int yVal;
		String inputChoice = "#";
		String inputWord;
		
		System.out.println("enter the x co-ordinate");
		xVal = s.nextInt();
		while (xVal > 14 || xVal < 0)
		{
			if (xVal < 14 && xVal > 0)
			{	
				System.out.println("enter the x co-ordinate");
				xVal = s.nextInt();
			}
			
			else if (r == 1 && turn == 0 && xVal ==7)
			{
				
			}
			
			else
			{
				System.out.println("Invalid number. Try Again");
				xVal = s.nextInt();
			}
		}
		
		
		System.out.println("enter the y co-ordinate");
		yVal = s.nextInt();
		while (yVal > 14 || yVal < 0) 
		{
			if (yVal < 14 && yVal > 0)
			{	
				System.out.println("enter the y co-ordinate");
				yVal = s.nextInt();
			}
			
			else
			{
				System.out.println("Invalid number. Try Again");
				yVal = s.nextInt();
			}
		}

		System.out.println("Enter your word!");
		
		inputWord = s.nextLine();
		inputWord = s.nextLine();
		
		
		
		System.out.println("Press H to place the word Horizontally, V for Vertically, 1 to Save and exit, or 2 to exit without saving.");
		System.out.println("Type anything else to skip your turn:");
		
		inputChoice = s.nextLine();

		switch(inputChoice.toLowerCase())
		{
			case "h":
				horizontal(xVal,yVal,inputWord.toLowerCase(), r);
				return false;
				
			case "v":
				vertical(xVal,yVal,inputWord.toLowerCase(), r);
				return false;
				
			case "1":
				saveGame("savefile.txt");
				System.out.println("Saved! goodbye :)");
				return true;
			
			case "2":
				System.out.println("Goodbye!");
				return true;
			
			default:
				System.out.println("Turn Skipped!");
				return false;
		}	
	}
	
	/**
	 * a method to place the world horizontally, and ensure it's a legal placement
	 * @param xValT - the y value specified (i have somehow mixed the values up, but it doesn't change anything) - int
	 * @param yValT - the x value specified - int
	 * @param input - the entered word to place - String
	 * @param r - the current round - int
	 */
	private void horizontal(int xValT, int yValT, String input, int r)
	{
		int y = xValT;
		int x = yValT;
		int counter = 0;
		boolean intersect = false;
		input.trim();
		input.toLowerCase();
		String[] word = input.split("");
		
		for(int i = 0; i < word.length; i++) 
		{
			if (r == 1 && turn == 0)
			{
				if (xValT == 7 && yValT == 7 && (x+word.length) < 15)
				{
					intersect = true;
					break;
				}
				
				else
				{
					System.out.println("First Word must start from 7,7 and cannot extend off the board! Try again:");
					placeWord(r);
					return;
				}
			}
			
			if (word[i].equals(board[x][y+i]))  
			{
				intersect = true;
				continue;
			}
			
		}
		
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < word.length; j++)			
			{
				if (i == x && intersect == true)
				{
					board[i][j+y] = word[counter];
					counter++;
				}
			}
		}
		
		if (intersect == true)
		{
			calcScore(input);
		}
		
		else 
		{
			System.out.println("Invalid Placement: Ending turn.");
		}
		
		intersect = false;
	}
	
	/**
	 *  a method to place the world vertically, and ensure it's a legal placement
	 * @param xValT - the y value specified (i have somehow mixed the values up, but it doesn't change anything) - int
	 * @param yValT - the x value specified - int
	 * @param input - the entered word to place on the table - String
	 * @param r - the current round - int
	 */
	private void vertical(int xValT, int yValT, String input, int r)
	{
		int y = xValT;					//has to flip ig, makes somewhat sense in my head?
		int x = yValT;					//lol i mixed it up, so x is y and y is x, should be fine
		int counter = 0;
		boolean intersect = false;
		input.trim();
		input.toLowerCase();
		String[] word = input.split("");
		
		for(int i = 0; i < word.length; i++) 
		{
			if (r == 1 && turn == 0)
			{
				if (xValT == 7 && yValT == 7 && (x + word.length) < 15)
				{
					intersect = true;
					break;
				}
				
				else
				{
					System.out.println("First Word must start from 7,7 and cannot extend off the board! Try again:");
					placeWord(r);
					return;
				}
			}
			
			if (word[i].equals(board[x+i][y]))  
			{
				intersect = true;
				continue;
			}
		}
		
		for(int i = 0; i < word.length; i++)
		{		
			for(int j = 0; j < board[i].length; j++)
			{	
				if (j == y && intersect == true)
				{
					board[i+x][j] = word[counter];
					counter++;
				}
			}
		}
		
		if (intersect == true)
		{
			calcScore(input);
		}
		
		else 
		{
			System.out.println("Invalid Placement: Ending turn.");
		}
		
		intersect = false;
	}
	
	
	/**
	 * A method to calculate the points awarded for the entered word and display the total of points they have now
	 * @param input - the user's entered word
	 */
	private void calcScore(String input)
	{
		String[] letters = {"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
		int[] scoring = {1,3,3,2,1,4,2,4,1,8,5,1,3,1,1,3,10,1,1,1,1,4,4,8,4,10};
		String[] word = input.split("");
		
		int points = 0;
		
		for (int i = 0; i < input.length(); i++)
		{	
			for (int j = 0; j<letters.length; j++)
			{
				if (word[i].equals(letters[j]))
				{
					points = scoring[j] + players[turn].getScore();
					System.out.println("\t" + word[i] +"\t"+ scoring[j] + " points\t" + "Total "+ points);
					players[turn].setScore(points);
					
				}	
			}
		}
	}
	
	/**
	 * a method to load in a saved version of the table and use that for the game
	 * @param fileName - the name of the file where the table is saved - String
	 */
	public void loadGame(String fileName)
	{
		FileReader fileReader = null;
		BufferedReader bufferedReader = null;
		String nextLine;
		try 
		{
			fileReader = new FileReader(fileName);
			bufferedReader = new BufferedReader(fileReader);
			nextLine = bufferedReader.readLine();
			String[] letter = nextLine.split(",");

			while (nextLine != null)
			{
				for (int i = 0; i < board.length; i++)
				{
					letter = nextLine.split(",");
					for(int j = 0; j < board[i].length; j++)
					{
						board[i][j] = letter[j];
					}
					nextLine = bufferedReader.readLine();
				}
				
				/*setNumPlayers();
				for (int k = 0; k < playerNum; k++)
				{
					nextLine = bufferedReader.readLine();
					String[] playerDetails = nextLine.split(",");
					players[k].setName(playerDetails[0]);
					players[k].setScore(Integer.parseInt(playerDetails[1]));
				}*/
				
	        }
		} 
		
		catch (FileNotFoundException e) 
		{
			System.out.println("An Error has occured: file not found");
		}
		
		
		 catch (IOException e)
        {
            System.out.println("Sorry, there has been a problem opening or reading from the file");
        }
		
		finally
		{
			if (bufferedReader != null)
			{
				try 
	            {
					bufferedReader.close();
				}
	            catch (IOException e)
	            {
	            	System.out.println("An Error has Occured: problem closing file");
	            }
			}
		}
	}
	
	/**
	 * A method to save the current table and all players with their names and scores to a file to be used again in another game
	 * @param fileName - the name of the file to save everything to - String
	 */
	public void saveGame(String fileName)
	{
		FileOutputStream outputStream = null;
		PrintWriter printWriter = null;
      
		try
		{
			outputStream = new FileOutputStream(fileName);
			printWriter = new PrintWriter(outputStream);
			
			for(int i = 0; i < board.length; i++)
			{
				for(int j = 0; j < board[i].length; j++)
				{
					printWriter.print(board[i][j] + ",");
				}
				printWriter.println();
			}
			
			printWriter.println();
			
			for (int i = 0; i < playerNum; i++)
			{
				printWriter.println(players[i].getName() + "," + players[i].getScore() + "\n");
			}
			
		}
      
		catch(IOException e)
		{
			System.out.println("An Error has Occured: problem opening or writing to file");
		}
      
		finally
		{
			if (printWriter != null)
			{
				printWriter.close();
			}
		}
	}
}

