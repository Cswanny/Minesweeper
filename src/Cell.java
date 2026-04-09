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
 * Version/date: 001 // 29 March 2026
 * 
 * Responsibilities of class: 
 * 	Store information for each cell, track flagged cells, track revealed mines, store the number of adjacent mines
 * 	Provides logic to reveal cells, provides ability to flag or unflag cells.
 * 
 */

public class Cell 
{   //A cell HAS-MANY potential attributes
	private boolean isMine;			//is or is not a mine
	private boolean isRevealed;		//is or is not revealed
	private boolean isFlagged;		//is or is not flagged.
    
	//A cell HAS-A number of adjacent mines.
	private int adjacentMines;

	//This is a constructor method that creates an empty cell.
    public Cell() 
    {	//sets the isMine variable boolean response to false.
        this.isMine = false;
        
        //sets the isRevealed variable boolean response to false.
        this.isRevealed = false;
        
        //sets the isFlagged variable boolean response to false.
        this.isFlagged = false;
        
        //Sets the adjacentMines to zero.
        this.adjacentMines = 0;
    }

    //Returns true if the cell IS-A mine.
    public boolean isMine() 
    {
        return isMine;
    }

    //A setter method to place a mine in the cell.
    public void setMine(boolean mine) 
    {
        this.isMine = mine;
    }

    //Returns true id the cell has been revealed.
    public boolean isRevealed() 
    {
        return isRevealed;
    }

    //when the user clicks, changes the state of the cell to revealed.
    public void reveal() 
    {
        this.isRevealed = true;
    }

    //returns true is the cell is flagged.
    public boolean isFlagged() 
    {
        return isFlagged;
    }

    //when the user right-clicks, toggles the state of the cell to either flagged or not flagged.
    public void toggleFlag() 
    {
        this.isFlagged = !this.isFlagged;
    }

    //returns the number of adjacent mines
    public int getAdjacentMines() 
    {
        return adjacentMines;
    }

    //A setter method to decide the number of mines to place.
    public void setAdjacentMines(int adjacentMines) 
    {
        this.adjacentMines = adjacentMines;
    }
}