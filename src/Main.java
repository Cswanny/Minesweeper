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
 * Responsibilities of class: This class allows for the game to be ran and creates a new instance of the board game to be played.
 * 
 * 
 */

import javax.swing.JOptionPane;

public class Main 
{	//creates a method to allow for a test of current function
    public static void main(String[] args) 
    {	
    	try
    	{//Creates a new game object  that is an 8x8 grid with 10 mines.
            Game game = new Game(8 ,8 ,10);
            
            //this creates the GUI to display the board visually.
            new GameGUI(game);
    	
        //if the code in the try block fails, then an error message will be displayed for the user.
    	} catch (Exception ex) 
    	{
    		JOptionPane.showMessageDialog(null, "The game could not start. \n\n Details: " + ex.getMessage(), "Startup Error", JOptionPane.ERROR_MESSAGE);
    	}
    }
}