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
 * Responsibilities of class: 
 * 	Creates and initializes a board, tests the core logic, displays the output of the game.
 * 
 * 
 */
public class Main 
{	//creates a method to allow for a test of current function
    public static void main(String[] args) 
    {	//Creates a new board (rows, columns, number of mines)
        Board board = new Board(8, 8, 10);

        //this reveals cells to test the recursion.
        board.revealCell(3, 3);
        
        //This prints the current board to make sure it functions
        board.printBoard();
    }
}