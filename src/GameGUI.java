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
 * Version/date: 001 // 20 April 2026
 * 
 * Responsibilities of class: to build and display the board, and interpret the cell information from the Cell classes,
 * 	also calls on Game class for rules and calculations.
 * 
 */
import javax.swing.*;
import java.awt.*;

public class GameGUI extends JFrame
{	//This GUI HAS-A Game object.
	private Game game;
	
	//this creates a panel that will hold the whole display.
	private JPanel boardPanel;
	
	//creates a label object for the title that will appear in the window.
	private JLabel titleLabel;
	
	//this stores the buttons for each cell.
	private JButton[][] buttons;
	
	//GameGUI.java has-a serialVersionUID
	private static final long serialVersionUID = 1L;
	
	//this is a constructor method to create an instance of this game.
	public GameGUI(Game game)
	{	//this does something
		this.game = game;
		
		//sets the title of the window
		setTitle("Minesweeper");
		
		//sets the default action when the window is closed.
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//puts the layout onto the frame.
		setLayout(new BorderLayout());
		
		//creates the label for the top of the window
		titleLabel = new JLabel("Minesweeper View", SwingConstants.CENTER);
		
		//adds the label to the top of the frame.
		add(titleLabel, BorderLayout.NORTH);
		
		//creates the panel for the board
		boardPanel = new JPanel();
		
		//get the board from the game class
		Board board = game.getBoard();
		
		//creates a 2D array of buttons with the board dimensions.
		buttons = new JButton[board.getRows()][board.getCols()];
		
		//sets the board panel to match the board dimensions.
        boardPanel.setLayout(new GridLayout(game.getBoard().getRows(), game.getBoard().getCols()));
        
        //adds the board panel to the center of the frame.
        add(boardPanel, BorderLayout.CENTER);
        
        //calls the method to fill the board panel with labels.
        buildBoard();
        
        //sizes the window to fit its contents.
        pack();
        
        //places the window in the center of the screen.
        setLocationRelativeTo(null);
        
        //makes the window visible.
        setVisible(true);
	}

	//This is helps create the grid for the GUI.
	private void buildBoard()
	{	//creates a board object from the game class.
		Board board = game.getBoard();
		
		//creates a nested loop to check each cell in the board.
		for (int row = 0; row < board.getRows(); row++)
		{
			for (int col = 0; col < board.getCols(); col++)
			{	//labels a new JButton and calls it button.
				JButton button = new JButton();
				
				//sets a border around each label for the grid effect.
				button.setBorder(BorderFactory.createEtchedBorder());
				
				//sets the size of each cell.
				button.setPreferredSize(new Dimension(40,40));
				
				//Adds a mouse listener for each button
				button.addMouseListener(new CellClickListener(game, this, row, col));
				
				//stores the buttons inside the button array.
				buttons[row][col] = button;
				
				//adds the buttons to the board panel for view.
				boardPanel.add(button);
			}
		}
		//Calls on the method to refresh the board display on start.
		refreshBoard();
	}
	
	//this updates the button display based on current states of the cells.
	public void refreshBoard()
	{
		Board board = game.getBoard();
		
		//creates a nested for loop to check each cell individually.
		for(int row = 0; row < board.getRows(); row++)
		{
			for(int col = 0; col < board.getCols(); col++)
			{	//gets the current cell from the board.
				Cell cell = board.getCell(row, col);
				
				JButton button = buttons[row][col];
				
				//creates an if-else if- else loop to check if the current state of the cell.
				if (cell.isFlagged())
                {	//if flagged is true, places an F on the cell.
                    button.setText("F");
                }
                //if not revealed leaves the cell blank.
                else if (!cell.isRevealed())
                {
                    button.setText("");
                    button.setEnabled(true);
                }
                //if the cell is revealed, then removes the ability to interact with the cell again.
                else
                {
                	if (cell.isMine())
                	{
                	    button.setText("*");
                	}
                	else
                	{
                	    int count = board.getAdjacentMineCount(row, col);
                	    
                	    button.setText(count == 0 ? "" : String.valueOf(count));
                	}
                    button.setEnabled(false);
                }
			}
		}
	}
}