/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References: (Images were obtained from emoji list on iPhone)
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
 * Version/date: 003 // 14 May 2026
 * 
 * Responsibilities of class: This class represents a subclass of the cell that is safe, it inherits from the super class
 * 	and provides its own behavior for adjacent mines after it is revealed.
 * 
 * EmptyCell IS-A Cell.
 */

import java.awt.Color;

public class EmptyCell extends Cell
{   //A Constructor method that calls on the super class to create an empty cell.
    public EmptyCell() 
    {
        super();
    }

    //Always returns false because this is NOT a mine.
    @Override
    public boolean isMine() 
    {
        return false;
    }

    //This overrides from the superclass to display the adjacent mine count in this empty cell.
	@Override
	public String getRevealText(int adjacentMineCount)
	{	//this displays either nothing (if the count equals 0) or the string value of the count of adjacent mines.
		return adjacentMineCount == 0 ? "" : String.valueOf(adjacentMineCount);
	}

	//this is a getter method to get the color of the empty cell.
	@Override
	public Color getRevealColor()
	{
		return Color.GRAY;
	}
}