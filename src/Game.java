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
 * Version/date: 001 // 14 April 2026
 * 
 * Responsibilities of class: This class creates and handles the flow of the game, as well as player actions.
 * 	This class also decides the win/loss conditions and keeps track of the overall states of the game.
 * 
 */
public class Game
{	//The game HAS-A Board.
	private Board board;
	
	//this tracks if the game is over or not.
	private boolean gameOver;
	
	//this tracks if the game is won or lost.
	private boolean won;
	
	//This is a constructor method to create a new game.
	public Game(int rows, int cols, int mines)
	{	//this creates the board using the board class.
		board = new Board(rows, cols, mines);
		
		//sets the initial value of the gameOver status to false.
		gameOver = false;
		
		//sets the initial value of won to false.
		won = false;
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
        {	//if true, the gameOver amd won values are set to true.
            gameOver = true;
            won = true;
            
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
