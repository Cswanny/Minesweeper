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
 * Responsibilities of class: This class manages the game state, controlling the reveal of cells, placing flags, and checking the conditions for
 *  win and loss, as well as determining when the game is over.
 * 
 */

public class Game
{	//The game HAS-A Board.
	private Board board;
	
	//The game HAS-A game over condition.
	private boolean gameOver;
	
	//The game HAS-A win condition.
	private boolean won;
	
	//Game HAS-A starting time.
	private long startTime;
	
	//Game HAS-A elapsed time.
	private long elapsedTime;
	
	//This is a constructor method to create a new game.
	public Game(int rows, int cols, int mines)
	{	//this creates the board using the board class.
		board = new Board(rows, cols, mines);
		
		//sets the initial value of the gameOver status to false.
		gameOver = false;
		
		//sets the initial value of won to false.
		won = false;
		
		//stores the starting system time.
		startTime = System.currentTimeMillis();
	}
	
	//This dictates the behavior of revealing a cell.
	public void reveal(int row, int col) 
    {	//this method first checks if the game is over before continuing.
        if (gameOver)
        {
        	return;
        }

        //this uses the getter method in Cell to check the clicked cell.
        Cell cell = board.getCell(row, col);

        //This prevents unneeded action if the cell is already revealed or flagged.
        if (cell.isRevealed() || cell.isFlagged())
        {
        	return;
        }

        //This if loop is used to check if the current cell is a mine
        if (cell.isMine()) 
        {	//if true, this reveals the cell, which will show the mine.
            cell.reveal();
            
            //this changes the boolean value to true which will end the game.
            gameOver = true;
            
            //this ensures that the won value is false.
            won = false;
            
            //this prints the line visible by the user.
            System.out.println("Game Over!");
            
            return;
        }
        
        //this performed the recursive checks to reveal "empty" cells surrounding the current cell, or shows the mine count of surrounding cells.
        board.revealCell(row, col);

        //Checks if the game has been won.
        if (checkWin()) 
        {	//if true, the gameOver and won values are set to true.
            gameOver = true;
            won = true;
            
            //calculates the total time for game.
            elapsedTime = (System.currentTimeMillis() - startTime) / 1000;
            
            //This prints a win statement to the user.
            System.out.println("You Win!");
        }
    }
	
	//this method dictates actions for right-clicking on a cell.
    public void toggleFlag(int row, int col) 
    {	//Creates an if loop to see if the game is over or not if true, it exits the method.
        if (gameOver) 
        {
        	return;
        }
        
        //this gets the information stored in that cell that was clicked.
        Cell cell = board.getCell(row, col);
        
        //creates an if loop to check if a cell has NOT been revealed.
        if (!cell.isRevealed()) 
        {	//calls on the method to toggle the flag on the cell.
            cell.toggleFlag();
        }
    }
	
    //this checks if the revealed cell number is equal to the total safe squares.
    private boolean checkWin() 
    {
        return board.countRevealedCells() == board.getTotalSafeCells();
    }

    //Getter method to get the elapsed time
    public long getElapsedTime()
    {
    	return elapsedTime;
    }
    
    //Getter method to check if the game is over.
    public boolean isGameOver() 
    {
        return gameOver;
    }
    
    //a getter method to say whether or not the game is won.
    public boolean isWon() 
    {
        return won;
    }

    //This gets the board for the game.
    public Board getBoard() 
    {
        return board;
    }
}