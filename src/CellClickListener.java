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
 * Responsibilities of class: This class handles the mouse clicks for the cell buttons. It determines whether the left or right click was performed
 * 	and refreshes the board as well as displays the win or loss message.
 * 
 * CellClickListener IS-A MouseAdapter
 */

//imports various java and javax classes for the cell listener.
import java.awt.event.*;
import javax.swing.JOptionPane;

public class CellClickListener extends MouseAdapter
{   //CellClickListener HAS-A Game object.
    private Game game;
    
    //CellClickListener HAS-A GameGUI object.
    private GameGUI gui;
    
    //Stores what row the clicked button is in.
    private int row;
    
    //Stores what column the clicked button is in.
    private int col;
    
    //Constructor that assigns the game, GUI, row, and column.
    public CellClickListener(Game game, GameGUI gui, int row, int col)
    {	
        this.game = game;
        this.gui = gui;
        this.row = row;
        this.col = col;
    }
    
    //This method runs when a mouse click occurs.
    @Override
    public void mouseClicked(MouseEvent e)
    {
        //Creates an if else loop to decide what is happening with the button, based on left or right clicks.
        if (e.getButton() == MouseEvent.BUTTON1)
        {	//calls on the reveal method to show what is under the button clicked.
            game.reveal(row, col);
            
        } else if (e.getButton() == MouseEvent.BUTTON3)
        {	//places a flag on the button when prompted to.
            game.toggleFlag(row, col);
        }
        
        //calls on the GameGUI to refresh the board after the button has been clicked or flagged.
        gui.refreshBoard();
        
        //Uses a nested if loop to check whether the game has been won or lost, and has action taken based on true or false.
        if (game.isGameOver())
        {
            if (game.isWon())
            {	//requests the user to input their name
            	String name = JOptionPane.showInputDialog(gui, "You win! Enter your name:");
            	
            	//checks to make sure the name is valid
            	if(name != null && !name.isEmpty())
            	{	//this adds the score and name to the high score file.
            		gui.getHighScoreManager().addScore(name, game.getElapsedTime());
            	}
            	
            	//displays a winning message to the user
                JOptionPane.showMessageDialog(gui, "You Win!\n Time: " + game.getElapsedTime() + " seconds");
            } else
            {	//displays a losing message to the user.
                JOptionPane.showMessageDialog(gui, "Game Over!");
            }
        }
    }
}