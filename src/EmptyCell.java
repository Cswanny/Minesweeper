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
 * Version/date: 003 // 14 May 2026
 * 
 * Responsibilities of class: This class represents a subclass of the cell that is safe, it inherits from the super class
 * 	and provides its own behavior for adjacent mines after it is revealed.
 * 
 */

import java.awt.Color;

//EmptyCell IS-A Cell.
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

    //This is a getter method that overrides from the superclass to display the adjacent mine count in this empty cell.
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