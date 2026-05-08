/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References:
 * 	Morelli, R., & Walde, R. (2016). Java, Java, Java: Object-Oriented Problem Solving. Retrieved from https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
 * 
 *  
 * Version/date: 001.1 // 10 April 2026
 * 
 * Responsibilities of class: The responsibility of this class is to establish the super class for the MineCell and EmptyCell class to work off of
 *  
 *
 */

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
//	public abstract int getAdjacentMines();
//	public abstract void setAdjacentMines(int count);
	public abstract String display();
}