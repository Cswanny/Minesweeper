/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References:
 * 	Class MouseAdapter. MouseAdapter (Java Platform SE 8 ). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/awt/event/MouseAdapter.html?utm_source=chatgpt.com 
 * 
 * 	Morelli, R., & Walde, R. (2016). Java, Java, Java: Object-Oriented Problem Solving. Retrieved from https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
 * 
 * 	MouseEvent (Java Platform SE 8 ). (2026, April 21). https://docs.oracle.com/javase/8/docs/api/java/awt/event/MouseEvent.html?utm_source=chatgpt.com 
 * 
 * Version/date: 001.1 // 10 April 2026
 * 
 * Responsibilities of class: 
 * 
 * 
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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
            {
                JOptionPane.showMessageDialog(gui, "You Win!");
            } else
            {
                JOptionPane.showMessageDialog(gui, "Game Over!");
            }
        }
    }
}