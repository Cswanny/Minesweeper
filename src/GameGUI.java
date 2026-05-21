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
 * Responsibilities of class: This class manages the visuals for the game, such as creating the window, placing the cells, connecting the user actions
 * 	to the game class and click listener class, and creates a refresh condition for the board after each click.
 * 
 * GameGUI IS-A JFrame
 */

//imports various java and javax classes for use by the GameGUI class
import javax.swing.*;
import java.awt.*;

public class GameGUI extends JFrame
{	//This GUI HAS-A Game object.
	private Game game;
	
	//this creates a panel that will hold the whole display.
	private JPanel boardPanel;
	
	//creates a label object for the title that will appear in the window.
	private JLabel titleLabel;
	
	//GameGUI HAS-MANY CellButtons in a 2D grid.
	private CellButton[][] buttons;
	
	//GameGUI HAS-A HighScoreManager.
	private HighScoreManager highScoreManager;
	
	//GameGUI HAS-A top panel for menu buttons.
	private JPanel topPanel;
	
	//GameGUI HAS-A  file button.
	private JButton quitButton;
	
	//GameGUI HAS-A info button.
	private JButton infoButton;
	
	//GameGUI HAS-A high score button.
	private JButton highScoreButton;
	
	//GameGUI.java has-a serialVersionUID
	private static final long serialVersionUID = 1L;
	
	//this is a constructor method to create an instance of this game.
	public GameGUI(Game game)
	{	//this does something
		this.game = game;
		
		//Creates the high score manager for this instance of the game.
		highScoreManager = new HighScoreManager("highscores.txt");
		
		//sets the title of the window
		setTitle("Minesweeper");
		
		//sets the default action when the window is closed.
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//puts the layout onto the frame.
		setLayout(new BorderLayout());
		
		//creates the label for the top of the window.
		titleLabel = new JLabel("Minesweeper View", SwingConstants.CENTER);

		//creates the top panel that holds the title and menu buttons.
		topPanel = new JPanel(new BorderLayout());

		//creates a panel for the three buttons.
		JPanel buttonPanel = new JPanel();

		//creates the menu buttons.
		quitButton = new JButton("Quit");
		infoButton = new JButton("Info");
		highScoreButton = new JButton("High Scores");

		//adds the buttons to the button panel.
		buttonPanel.add(quitButton);
		buttonPanel.add(infoButton);
		buttonPanel.add(highScoreButton);

		//adds the title and button panel to the top panel.
		topPanel.add(titleLabel, BorderLayout.NORTH);
		topPanel.add(buttonPanel, BorderLayout.SOUTH);

		//closes the game when the File button is clicked.
		quitButton.addActionListener(e -> System.exit(0));

		//shows information about the game.
		infoButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Created by: Christopher Swanson\nContact: christopherswanson92@gmail.com"));

		//shows the high score list.
		highScoreButton.addActionListener(e -> showHighScores());
		
		//adds the full top panel above the board.
		add(topPanel, BorderLayout.NORTH);
		
		//creates the panel for the board
		boardPanel = new JPanel();
		
		//get the board from the game class
		Board board = game.getBoard();
		
		//creates a 2D array of buttons with the board dimensions.
		buttons = new CellButton[board.getRows()][board.getCols()];
		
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
				CellButton button = new CellButton(board.getCell(row, col),row,col);
				
				//Creates colors for the tiles, for the ability to differentiate between tiles.
				button.setOpaque(true);
				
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
	
	//Getter method to return the high score manager.
	public HighScoreManager getHighScoreManager()
	{
		return highScoreManager;
	}
	
	//this updates the button display based on current states of the cells.
	public void refreshBoard()
	{	//creates a board object called board, and makes it equal to the game class method of getBoard.
	    Board board = game.getBoard();

	    //creates a nested for loop to go through all cell positions in the 2D grid.
	    for (int row = 0; row < board.getRows(); row++)
	    {
	        for (int col = 0; col < board.getCols(); col++)
	        {	//gets the button location, and calls it button for ease of use.
	            CellButton button = buttons[row][col];

	            //sets the count for adjacent mines to be stored in this cell.
	            int adjacentMineCount = board.getAdjacentMineCount(row, col);
	            
	            //updates the appearance of this button.
	            button.updateAppearance(adjacentMineCount);
	        }
	    }
	}
	
	//Displays the high score list.
	private void showHighScores()
	{	//creates a message variable and has it empty to start.
	    String message = "";
	    
	    //creates a for loop to show the saved scores on the screen.
	    for (HighScore score : highScoreManager.getScores())
	    {
	        message += score.getName() + " - " + score.getTime() + " seconds\n";
	    }

	    //creates an if loop to display a message if the message is blank
	    if (message.equals(""))
	    {
	        message = "No high scores yet.";
	    }

	    //displays the high scores.
	    JOptionPane.showMessageDialog(this, message, "High Scores", JOptionPane.INFORMATION_MESSAGE);
	}
}