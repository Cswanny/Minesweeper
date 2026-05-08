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
 * Responsibilities of class: The responsibility of MineCell is to create a cell with a mine from the super class Cell.
 *
 * MineCell IS-A Cell.
 */
public class MineCell extends Cell
{	//Calls on the super class to create a MineCell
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
	
//	//This overrides the super class but does nothing, because it a mine does not deal with adjacent mine information.
//	@Override
//	public int getAdjacentMines()
//	{
//		return -1;
//	}
//	
//	//This overrides the super class but does nothing, because it a mine does not deal with adjacent mine information.
//	@Override
//	public void setAdjacentMines(int count)
//	{
//		//empty because mines do not store counts, only EmptyCells do.
//	}
	
	//This is for the visual display that shows the mines on the debug view.
	@Override
	public String display()
	{
		return "* ";
	}
}