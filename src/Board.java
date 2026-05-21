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
 * Responsibilities of class: This class manages the game logic, creates the grid of cells, decides where mines go, 
 *  checks the adjacent mines and updates the counts, and checks validity of cells.
 * 
 * 
 */

//Imports the random generator for mine placement
import java.util.Random;

public class Board 
{	//A Board HAS-MANY cells that IS-A grid
    private Cell[][] grid;
    
    //A Board HAS-MANY Rows
    private int rows;
    
    //A Board HAS-MANY columns
    private int cols;
    
    //A Board HAS-A/MANY Mine(s)
    private int totalMines;
    
    //Board HAS-MANY adjacent mine counts that are stored in a 2d array
    private int[][] adjacentMineCounts;

    //This is a constructor method that intializes the board and places mines in cells
    public Board(int rows, int cols, int totalMines) 
    {	//throws an exception if the row or column values are not valid
    	if (rows <= 0 || cols <= 0)
    	{
    		throw new IllegalArgumentException("Rows and Columns must be greater than 0.");
    	}
    	
    	//checks if the mine count is valid.
    	if (totalMines < 0 || totalMines > rows * cols)
    	{
    		throw new IllegalArgumentException("Invalid number of mines.");
    	}
    	
    	//initialize the rows for this current board.
        this.rows = rows;
        
        //initialize the columns for this current board.
        this.cols = cols;
        
        //initialize the mines for this current board.
        this.totalMines = totalMines;

        //this creates a 2D grid that will hold the cells in row/column form.
        grid = new Cell[rows][cols];
        
        //this stores the count of adjacent mines in the cell positions.
        adjacentMineCounts = new int[rows][cols];

        //calls on the method to initialize this board.
        initializeBoard();
        
        //calls on the method to randomly place the mines.
        placeMines();
        
        //calls on the method to get the number of adjacent mines.
        calculateAdjacents();
    }

    //Creates a cell to place in every spot of the board
    private void initializeBoard() 
    {	//This creates a nested loop to place cells across every row then every column until every cell has been placed.
        for (int row = 0; row < rows; row++) 
        {	
            for (int col = 0; col < cols; col++) 
            {	//this is where the new cell is created and placed in the current spot
                grid[row][col] = new EmptyCell();
            }
        }
    }

    //This randomly places the mines on the board
    private void placeMines() 
    {	//creates a new random number object from the java utility.
        Random rand = new Random();
        
        //creates a for loop
        for (int placed = 0; placed < totalMines;)
        {	//creates a row and col variable and sets it equal to a random number for each.
            int row = rand.nextInt(rows);
            int col = rand.nextInt(cols);
            
            //this creates an if loop to check if the specific location is NOT a mine.
            if (!grid[row][col].isMine())
            {	//this adds a new mine at this specific location on the grid.
                grid[row][col] = new MineCell();
                
                //this increments the number of mines placed.
                placed++;
            }
        }
    }

    //Calculates the number of adjacent mines for each cell, and sends it to the Cell to store.
    private void calculateAdjacents() 
    {	//creates a nested loop to cycle through the entire grid of cells.
        for (int row = 0; row < rows; row++) 
        {
            for (int col = 0; col < cols; col++) 
            {
                //Only calculate if the cell is NOT a mine
                if (!grid[row][col].isMine()) 
                {	//starts count at 0.
                    int count = 0;

                    //Creates another nested loop to check the surrounding cells adjacent to the one in question.
                    for (int drow = -1; drow <= 1; drow++) 
                    {
                        for (int dcol = -1; dcol <= 1; dcol++) 
                        {	//creates a newrow or newcol for each of the 8 positions around the cell.
                            int newRow = row + drow;
                            int newCol = col + dcol;
                            
                            //This creates an if loop to see if the position being examined is valid, or an actual position on the board.
                            if (isValid(newRow, newCol) && grid[newRow][newCol].isMine()) 
                            {	//if true it increments the count.
                                count++;
                            }
                        }
                    }
                    
                    //this sets the mine count within each cell (increasing for each mine that is adjacent)
                    adjacentMineCounts[row][col] = count;
                }
            }
        }
    }

	//this is a getter method that gets the adjacent mine count.
    public int getAdjacentMineCount(int row, int col)
	{	//creates an if loop to check if a position is valid or not.
	    if (!isValid(row, col))
	    {	//throws an exception if the check turns out to be invalid.
	        throw new IllegalArgumentException("Invalid position");
	    }
	    
	    //this returns the number stored in the variable.
	    return adjacentMineCounts[row][col];
	}
    
    //Reveals a cell and through recursion reveals neighboring empty cells.
    public void revealCell(int row, int col) 
    {	//stops if the coordinates are outside the grid.
        if (!isValid(row, col)) 
        {
        	return;
        }

        //Creates a variable cell that references the cell object in that specific spot in the grid.
        Cell cell = grid[row][col];

        //stops if the cell is already revealed or been flagged.
        if (cell.isRevealed() || cell.isFlagged()) 
        {
        	return;
        }

        //reveals the current cell.
        cell.reveal();

        //creates a nested loop to check if the cell has no adjacent mines, reveal surrounding cells **Recursive logic**
        if (!cell.isMine() && getAdjacentMineCount(row, col) == 0)
        {	
            for (int drow = -1; drow <= 1; drow++) 
            {
                for (int dcol = -1; dcol <= 1; dcol++) 
                {	//this skips the current cell for the recursive action.
                	if(!(drow == 0 && dcol == 0))
                	{	//this method reveals the current cell.
                		revealCell(row + drow, col + dcol);
                	}
                }
            }
        }
    }

    //This checks if the given coordinates are within the boundaries.
    private boolean isValid(int row, int col) 
    {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }
    
    //this is a getter method that gets the specific cell position.
    public Cell getCell(int row,int col)
    {	//creates an if loop to check if a cell is NOT valid.
    	if(!isValid(row,col))
    	{	//throws an exception if this check is true.
    		throw new IllegalArgumentException("Invalid position");
    	}
    	
    	//returns the what is stored in that spot in the grid.
    	return grid[row][col];
    }
    
    //This method counts the revealed cells for future use.
    public int countRevealedCells() 
    {	//initiates the count at zero to start.
        int count = 0;

        //Creates a nested loop to run through all grid squares
        for (int r = 0; r < rows; r++) 
        {
            for (int c = 0; c < cols; c++) 
            {	//adds to the count if the cell is revealed AND is NOT a mine.
                if (grid[r][c].isRevealed() && !grid[r][c].isMine()) 
                {	//this increments the count.
                    count++;
                }
            }
        }

        //returns the total count.
        return count;
    }
    
    //A getter method to check the total number of safe cells each game.
    public int getTotalSafeCells() 
    {
        return rows * cols - totalMines;
    }
    
    //A getter method to return the number of rows.
    public int getRows()
    {
    	return rows;
    }

    //A getter method to return the number of columns.
    public int getCols()
    {
    	return cols;
    }
}