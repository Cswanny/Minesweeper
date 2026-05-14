/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References:
 * 	Class MouseAdapter. MouseAdapter (Java Platform SE 8 ). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/awt/event/MouseAdapter.html?utm_source 
 * 
 * 	Equality, relational, and conditional operators. Equality, Relational, and Conditional Operators (The JavaTM Tutorials > Learning the Java Language > Language Basics). (n.d.). https://docs.oracle.com/javase/tutorial/java/nutsandbolts/op2.html?utm_source 
 * 
 * 	File (java platform SE 8). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/io/File.html?utm_source 
 * 
 * 	Morelli, R., & Walde, R. (2016). Java, Java, Java: Object-Oriented Problem Solving. Retrieved from https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
 * 
 * 	MouseEvent (Java Platform SE 8 ). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/awt/event/MouseEvent.html?utm_source
 * 
 * 	Nurkiewicz, T. (2016, August 5). Guide to time and date in Java. Around IT In 256 Seconds By Tomasz Nurkiewicz. https://nurkiewicz.com/2016/08/guide-to-time-and-date-in-java.html 
 * 
 * 	PrintWriter (Java Platform SE 8 ). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/io/PrintWriter.html?utm_source 
 * 
 * 	Scanner (java platform SE 8 ). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html?utm_source 
 * 
 * Version/date: 002 // 11 May 2026
 * 
 * Responsibilities of class: This class is responsible for maintaining the array list of the high score class, and creating exceptions
 *  for invalid information, and communicating with the GameGUI for the high score list.
 *
 * 
 */

import java.io.*;
import java.util.*;

public class HighScoreManager
{	//HighScoreManager HAS-MANY high scores stored in an array list.
	private ArrayList<HighScore> scores;
	
	//HighScoreManager HAS-A file name where the files are saved.
	private String fileName;
	
	//Constructor method to create and story the list and loads the previous high scores.
	public HighScoreManager(String fileName)
	{
		this.fileName = fileName;
		
		//creates a new variable that is an array list.
		scores = new ArrayList<HighScore>();
		
		//calls on the loadScores method to pull up previous scores.
		loadScores();
	}
	
	//this is an adder method for the high scores.
	public void addScore(String name, long time)
	{	//this adds the score to the high score list.
		scores.add(new HighScore(name,time));
		
		//this saves the new high score to the array list.
		saveScores();
	}
	
	//this is a getter method for getting the high scores.
	public ArrayList<HighScore> getScores()
	{
		return scores;
	}
	
	//reads the scores from the high scores file
	private void loadScores()
	{	//this try block attempts to read data from the high score file.
		try 
		{	//creates a file object using the stored file name.
			File file = new File(fileName);
			
			//this creates a for loop to make sure the file does NOT exist.
			if(!file.exists())
			{
				file.createNewFile();
			}
			
			//creates a scanner obkect to read the file.
			Scanner input = new Scanner(file);
			
			//continues looping where there are lines still unread in the file.
			while (input.hasNextLine())
			{	//stores the current line from the file
				String line = input.nextLine();
				
				//separates the parts of the line by the comma.
				String[] parts = line.split(" ,");
				
				//creates an if loop to check the line contains two parts.
				if (parts.length == 2)
				{	//stores the first part as the name.
					String name = parts[0];
					
					//converts the stored value from a string to a "long value".
					long time = Long.parseLong(parts[1]);
					
					//creates a new HighScore object and adds it to the score list.
					scores.add(new HighScore(name,time));
				}
			}
			
			//closes the scanner when this completes.
			input.close();
		
		//inputs a catch block for action if the try block fails.
		} catch (IOException e)
		{
			System.out.println("Could not load High Scores.");
		}
	}
	
	//writes all high scores to the text file
	private void saveScores()
	{
		try
		{	//creates a print writer object to write the file.
			PrintWriter output = new PrintWriter(fileName);
			
			//loops through every high score object in the array list.
			for (HighScore score : scores)
			{
				output.println(score.toString());
			}
			
			//closes the print writer once the file is done.
			output.close();
			
		//this catch displays the error message if the try block fails.
		} catch (IOException e)
		{
			System.out.println("Could not save High Scores");
		}
	}
}
