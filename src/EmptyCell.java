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
 * Version/date: 001.1 // 29 March 2026
 * 
 * Responsibilities of class: The responsibility of EmptyCell is to create an empty cell from the super class Cell.
 *
 * EmptyCell IS-A Cell.
 */
public class EmptyCell extends Cell
{	//An EmptyCell HAS-A number of adjacent mines.
    private int adjacentMines;

    //A Constructor method that calls on the super class to create an empty cell.
    public EmptyCell() 
    {
        super();
        
        //this adds to the initialization, a count of the adjacent mines.
        this.adjacentMines = 0;
    }

    //Returns false because this is NOT a mine.
    @Override
    public boolean isMine() 
    {
        return false;
    }

//    //this returns the stored number of adjacent mines, which is calculated in the Board Class.
//    @Override
//    public int getAdjacentMines() 
//    {
//        return adjacentMines;
//    }
//
//    //this stores the count for this cell.
//    @Override
//    public void setAdjacentMines(int count) 
//    {
//        this.adjacentMines = count;
//    }

    //This prints the count of adjacent mines and a space on to the debug view.
    @Override
    public String display() 
    {
        return adjacentMines + " ";
    }
}