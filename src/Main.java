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
 * 	Right now this is the tester class to print the board for debugging purposes.
 * 
 * 
 */
public class Main 
{	//creates a method to allow for a test of current function
    public static void main(String[] args) 
    {	//Creates a new game object  that is an 8x8 grid with 10 mines.
        Game game = new Game(8 ,8 ,10);
        
        //this prints the board to make sure everything is created properly
        game.getBoard().printBoard();
    }
}