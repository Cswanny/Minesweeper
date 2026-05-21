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
 * Responsibilities of class: This class represents a single cell on the board, it is the super class to all mine subclasses
 * 	it stores information for each cell, if it is or is not revealed or flagged.
 * 
 */

import java.awt.Color;

public abstract class Cell
{	//this determines the state of the cell, if it is revealed or hidden.
	private boolean isRevealed;
	
	//this determines the state of the cell, if it is flagged or not.
	private boolean isFlagged;
	
	//This is a constructor method that the subclasses will call on
	public Cell()
	{	//starts the cell being created as NOT revealed and NOT flagged.
		this.isRevealed = false;
		this.isFlagged = false;
	}
	
	//this returns true or false based on if a cell is reveal or not.
	public boolean isRevealed()
	{
		return isRevealed;
	}
	
	//when this method is called, reveals the clicked cell
	public void reveal()
	{
		this.isRevealed = true;
	}
	
	//Returns whether the cell is flagged or not
	public boolean isFlagged()
	{
		return isFlagged;
	}
	
	//this method toggles the "flagged state" to true or false.
	public void toggleFlag()
	{
		this.isFlagged = !this.isFlagged;
	}
	
	//Methods that are for the subclasses to call on to use. (NOT USED IN THIS CLASS)
	public abstract boolean isMine();
	public abstract String getRevealText(int adjacentMineCount);
	public abstract Color getRevealColor();
}