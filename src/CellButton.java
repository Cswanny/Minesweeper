/**
 * Lead Author(s): Christopher Swanson // 5550093689
 * 
 * Other contributors:
 * <<add additional contributors (mentors, tutors, friends) here, with contact information>>
 * 
 * References: (Images were obtained from emoji list on iPhone)
 * 
 * 	Morelli, R., & Walde, R. (2016). Java, Java, Java: Object-Oriented Problem Solving. Retrieved from https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
 * 
 * Version/date: 003 // 14 May 2026
 * 
 * Responsibilities of class: This class represents the visual display for the GUI and the cell and handles the interactions
 * 	between them. it updates the appearance based on the current state from the GUI.
 * 
 */

//imports all java and javax classes for use by the CellButton class.
import javax.swing.*;
import java.awt.*;

//CellButton IS-A JButton.
public class CellButton extends JButton
{	//CellButton HAS-A cell object
	private Cell cell;
	
	//CellButton HAS-A row position.
	private int row;
	
	//CellButton HAS-A column position.
	private int col;
	
	//CellButton.java HAS-A serialVersionUID.
	private static final long serialVersionUID = 1L;

	//this is a constructor, that uses the super class to create buttons for each location on the board.
	public CellButton(Cell cell, int row, int col)
	{
		super();
		this.cell = cell;
		this.row = row;
		this.col = col;
		
		//Creates colors for the tiles, for the ability to differentiate between tiles in different states.
		setOpaque(true);
		
		//sets a border around each label for the grid effect.
		setBorder(BorderFactory.createEtchedBorder());
		
		//sets the size of each cell.
		setPreferredSize(new Dimension(40,40));
		
		//creates the cell to start as click-able and blank on the face.
		setText("");
		
		//sets the button 
		setEnabled(true);
	}
	
	//this method creates appearance updates for after each click of a tile.
	public void updateAppearance(int adjacentMineCount)
    {	//ensures the tile is set to enabled.
        setEnabled(true);
		
		//creates an if-else loop to check if a cell is or is not revealed.
        if (!cell.isRevealed())
        {	//creates an is-else loop to see if the clicked tile is flagged or not.
            if (cell.isFlagged())
            {	//if true, displays this symbol and changes the tile color to green.
                setText(" ⛳️");
                setBackground(Color.GREEN);
            } else
            {	//if not true, keeps it blank and sets the color to light gray
                setText("");
                setBackground(Color.CYAN);
            }
        } else
        {	//changes the color of the clicked tile to darker gray
        	setBackground(cell.getRevealColor());
        	
        	//displays the number of adjacent mines on the tile.
            setText(cell.getRevealText(adjacentMineCount));
        }
    }
	
	//this is a getter method for what is stored in cell.
	public Cell getCell()
	{
		return cell;
	}
	
	//this is a getter method for what is stored in row.
	public int getRow()
	{
		return row;
	}
	
	//this is a getter method for what is stored in col.
	public int getCol()
	{
		return col;
	}
}