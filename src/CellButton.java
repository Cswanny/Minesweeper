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
 * Responsibilities of class: This class represents the visual display for the GUI and the cell and handles the interactions
 * 	between them. it updates the appearance based on the current state from the GUI.
 * 
 * CellButton IS-A JButton
 */

//imports all java and javax classes for use by the CellButton class.
import javax.swing.*;
import java.awt.*;

public class CellButton extends JButton
{	//CellButton HAS-A cell object
	private Cell cell;
	
	//CellButton HAS-A row position.
	private int row;
	
	//CellButton HAS-A column position.
	private int col;
	
	//CellButton.java has-a serialVersionUID
	private static final long serialVersionUID = 1L;

	//this is a constructor, that uses the super class to create buttons for each location on the board.
	public CellButton(Cell cell, int row, int col)
	{
		super();
		this.cell = cell;
		this.row = row;
		this.col = col;
		
		//Creates colors for the tiles, for the ability to differentiate between tiles.
		setOpaque(true);
		
		//sets a border around each label for the grid effect.
		setBorder(BorderFactory.createEtchedBorder());
		
		//sets the size of each cell.
		setPreferredSize(new Dimension(40,40));
		
		//creates the cell to start as click-able and blank on the face.
		setText("");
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