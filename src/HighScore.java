/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References: 
 * 
 * 	Morelli, R., & Walde, R. (2016). Java, Java, Java: Object-Oriented Problem Solving. Retrieved from https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
 * 
 * 	Nurkiewicz, T. (2016, August 5). Guide to time and date in Java. Around IT In 256 Seconds By Tomasz Nurkiewicz. https://nurkiewicz.com/2016/08/guide-to-time-and-date-in-java.html 
 * 
 * 
 * Version/date: 003 // 14 May 2026
 * 
 * Responsibilities of class: This class is responsible for storing high score data for the game for the high score manager class.
 *
 */

public class HighScore
{	//HighScore HAS-A name associated with it.
	private String name;
	
	//HighScore HAS-A time associated with it.
	private long time;
	
	//this is a constructor to create a high score entry for the end of a game.
	public HighScore(String name, long time)
	{
		this.name = name;
		this.time = time;
	}
	
	//this is a getter method for the name.
	public String getName()
	{
		return name;
	}
	
	//this is a getter method for the time.
	public long getTime()
	{
		return time;
	}
	
	//this is a getter method for the full high score entry.
	@Override
	public String toString()
	{
		return name + " ," + time;
	}
}