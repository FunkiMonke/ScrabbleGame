package scrabbleGame;

/**
 * a class to represent a Player which holds their individual score and name
 * @author imran
 * @version 1.0
 */

public class Player 
{
	//Fields
	private int score;
	private String name;
	
	/*
	 * Constructor Class to set fields to a default value
	 */
	public Player()
	{
		score = 0;
		name = "_";
	}
	
	/*
	 * Second Constructor Class to set fields to inputted values
	 */
	public Player(String tName)
	{
		score = 0;
		name = tName;
	}
	
	/**
	 * A method to get the player's score 
	 * @return - score - the player's score - int
	 */
	public int getScore()
	{
		return score;
	}
	
	/**
	 * A method to set the Player's Score
	 * @param s - the player's current score - int
	 */
	public void setScore(int s)
	{
		score = s;
	}
	
	/**
	 * a method to get the player's name
	 * @return name - player's name - String
	 */
	public String getName()
	{
		return name;
	}
	
	/**
	 * a method to set the player's name
	 * @param n - the player's name - String
	 */
	public void setName(String n)
	{
		name = n;
	}
}


