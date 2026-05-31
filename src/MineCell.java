/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References:
 * 	Morelli, R., & Walde, R. (2016). Java, Java, Java: Object-Oriented Problem Solving. Retrieved from https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
 * 
 * Version/date: 003 // 14 May 2026
 * 
 * Responsibilities of class:  This class represents mine cells it inherits behaviors from the super class and provides 
 * 	its own behavior of display when it is revealed.
 * 
 */

import java.awt.Color;

//MineCell IS-A Cell.
public class MineCell extends Cell
{	//Calls on the super class to create a MineCell.
	public MineCell()
	{	//initializes the cell.
		super();
	}
	
	//this overrides the super class method to set the value to true.
	@Override
	public boolean isMine()
	{
		return true;
	}

	//this is a getter method for the reveal of the tile once clicked.
	@Override
	public String getRevealText(int adjacentMineCount)
	{
		//displays this symbol on revealed mines.
		return "💣";
	}

	//this is a getter method to reveal the color of the mine cell.
	@Override
	public Color getRevealColor()
	{
		return Color.RED;
	}
}