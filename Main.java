/*

           LINKEDIN QUEENS CHALLENGE SOLVER
           
    ---------------------------------------------------------------
    
    Problem Description:
    
    This program solves a variation of the classical
    N-Queens problem with additional constraints.

    The goal is to place exactly N Queens on an N × N grid
    such that:

        1) Exactly one Queen per row
        2) Exactly one Queen per column
        3) Exactly one Queen per color region
        4) No two Queens are adjacent (including diagonally)

    Unlike classical N-Queens:
    
        - Long diagonal attacks are allowed.
        - Only immediate 8-direction adjacency is restricted.
        - Board is divided into N colored regions.
        - Each region must contain exactly one Queen.

    ---------------------------------------------------------------
    
    Constraints:

        1) Grid Size:
            - N must be positive.
            - Grid is N × N.

        2) Row Constraint:
            - Exactly one Queen per row.

        3) Column Constraint:
            - Exactly one Queen per column.

        4) Color Constraint:
            - Each color ID from 1 to N
              must contain exactly one Queen.

        5) Adjacency Constraint:
            - A Queen cannot be placed in any of the
              8 neighboring cells of another Queen.

        6) Input:
            - Grid values must be between 1 and N.
            - Each cell contains a region ID.
            
            
    ---------------------------------------------------------------

    Input / output :
    
    1)
        N=4
        
        Given grid : 
         1  1  1  2 
         1  1  2  2 
         3  3  3  4 
         4  4  4  4 
        
        Solution : 
         .  Q  .  . 
         .  .  .  Q 
         Q  .  .  . 
         .  .  Q  . 
         
         
         
         

    2)
        N=7
       
        Given grid : 
         1  1  1  2  2  2  3 
         2  2  2  2  2  2  3 
         2  2  2  2  4  4  4 
         2  2  5  2  2  2  2 
         2  2  5  5  2  2  2 
         2  6  6  7  2  2  2 
         2  2  2  7  7  2  2 
        
        Solution : 
         Q  .  .  .  .  .  . 
         .  .  .  .  .  .  Q 
         .  .  .  .  Q  .  . 
         .  .  Q  .  .  .  . 
         .  .  .  .  .  Q  . 
         .  Q  .  .  .  .  . 
         .  .  .  Q  .  .  . 


    
    3)
    
        N=9
        
        Given grid : 
         1  2  3  3  2  2  4  4  2 
         1  2  2  3  3  2  4  4  2 
         1  2  2  2  2  2  2  2  2 
         1  2  5  5  2  2  2  6  6 
         7  7  7  5  2  2  6  6  7 
         7  7  7  5  2  7  7  7  7 
         8  7  7  7  7  7  9  7  7 
         8  8  8  7  7  9  9  7  7 
         7  7  7  7  7  7  9  7  7 
        
        Solution : 
         .  .  Q  .  .  .  .  .  . 
         .  .  .  .  .  .  .  Q  . 
         Q  .  .  .  .  .  .  .  . 
         .  .  .  .  .  .  .  .  Q 
         .  .  .  .  .  Q  .  .  . 
         .  .  .  Q  .  .  .  .  . 
         .  .  .  .  .  .  Q  .  . 
         .  Q  .  .  .  .  .  .  . 
         .  .  .  .  Q  .  .  .  . 
         
    ---------------------------------------------------------------
    
    Approach Explanation:
    ---------------------
    
    The solver uses a Recursive Backtracking (DFS)
    strategy to place exactly N queens on an N × N grid
    while satisfying all given constraints.
    
    The constraints are:
        -> Exactly one queen per row
        -> Exactly one queen per column
        -> Exactly one queen per color region
        -> No two queens can be adjacent
    
    
    1) Preprocessing and Input Validation:
    
        -> The user enters the grid size N.
        -> The user provides an N × N matrix where each cell contains 
           a color ID.
        -> Each color ID must be within the range [1, N].
        -> If any value falls outside this range, the grid is considered
           invalid and the user must re-enter the entire grid.
        -> Solving begins only after valid input is provided.
    
    
    2) Backtracking Strategy:
    
        -> The algorithm places queens row by row, starting from row 0.
        -> Since exactly one queen must be placed per row,
           the recursion processes one row at a time.
        -> For a given row r, the algorithm iterates through
           all columns c from 0 to N-1.
        -> For each cell (r, c), it checks whether placing
           a queen there satisfies all constraints.
    
    
    3) Validity Checking:
    
        Before placing a queen at (r, c), three conditions
        must be satisfied:
    
        a) Column Constraint:
            -> The column must not already contain a queen.
            -> Checked using the array: colUsed[c].
    
        b) Color Region Constraint:
            -> The color region of the cell must not already
              contain a queen.
            -> Checked using: colorUsed[grid[r][c]].
    
        c) Adjacency Constraint:
            -> The 8 neighboring cells around (r, c) are checked.
            -> If any neighboring cell already contains a queen,
               the placement is invalid.
            -> Only valid board indices are considered.
    
        If all three conditions are satisfied, the placement
        is considered valid.
        
        
    
    4) Recursive Placement:
    
        If a valid cell is found:
            -> Place the queen (res[r][c] = 1)
            -> Mark the column as used
            -> Mark the color region as used
            
        Recursively call solve(r + 1) to process the next row.
    
        If the recursive call succeeds (all rows filled),
        the solution is complete.
        
    
    5) Backtracking (Undo):
    
        ->If placing a queen leads to a dead end (no valid
          configuration),the algorithm removes the queen:
                res[r][c] = 0
                colUsed[c] = false
                colorUsed[color] = false
            
        ->It then tries the next column in the same row.
        
        ->If all columns fail for a row, the function
          returns to the previous row.
          
    
    6) Termination Conditions:
    
        -> When r == N, all rows have been successfully filled.
           A valid configuration has been found.
        -> If all possible placements are explored and no
           configuration satisfies all constraints,the program 
           reports that no solution exists.
           
    ---------------------------------------------------------------
    
    Complexity Analysis:
    ---------------------
    
    
    Time Complexity:
    ----------------
    
        Worst Case:
            O(N!)
    
        Reason:
            Each row attempts up to N columns, and
            backtracking explores permutations.
    
        Practical runtime is significantly reduced
        due to pruning from column, color, and
        adjacency constraints.
    
    
    Space Complexity:
    -----------------
    
        O(N²)  → grid and result matrix
        O(N)   → column tracking
        O(N)   → color tracking
        O(N)   → recursion stack depth
    
    ---------------------------------------------------------------
    
    
    Author: Abhinay Reddy
    Date : March 2026
*/






import java.util.*;

public class Main
{
    
    /*
    
        Global Variables : 
        ------------------
        
        n : Size of the grid (N × N).
        
        solved : Indicates whether a valid solution is found (boolean) .
        
        grid[][] : Stores color region IDs of each cell.
        
        colUsed[] : Tracks used columns (ensures one queen per column).
        
        colorUsed[] : Tracks used color regions (ensures one queen per region).
        
        res[][] : Stores queen placements (1 = Queen,0 = Empty).
        
        dirX[], dirY[] : Direction arrays used to check 8 neighboring cells.
        
    */
    
    
	static int n; // size of the grid
	static boolean solved = false; // to check whether exists a valid solution or not
	static int grid[][]; // the input color region IDs
	static boolean colUsed[]; // tracks cols
	static boolean colorUsed[]; // tracks colors
	static int res[][]; // stores the queens placement
	
	static int dirX[] = {-1, -1, -1, 0, 0, 1, 1, 1}; // to check the neighboring cells
    static int dirY[] = {-1, 0, 1, -1, 1, -1, 0, 1};
    
    
    
    
	/*
	
    	isAdjacent() Function :
        -----------------------
        
        Purpose:
            Checks whether placing a queen at (r,c)
            violates the adjacency rule.
        
        Returns:
            true  -> Safe placement
            false -> Adjacent queen exists
        
        Time Complexity: O(1)
        
	*/
	
	public static boolean isAdjacent(int r,int c)
	{
	    
	    // check whether the neighboring cells contains queen or not
        for(int k=0;k<8;k++)
        {
            int ni = r+dirX[k];
            int nj = c+dirY[k];
            if(ni>=0 && ni<n && nj>=0 && nj<n) // to check whether(r,c) in grid or not
            {
                if(res[ni][nj]==1) return false;
            }
        }
        return true;
    }
    
    
    
    
    /*
        solve() Function :
        ------------------
        
        Purpose:
            Recursive backtracking function to place queens row by row.
        
        Logic:
            -> If r==n,solution is found.
            -> For each column in row r:
                 - Check column unused.
                 - Check color unused.
                 - Check adjacency rule.
            -> If valid:
                 Place queen and recurse to next row.
            -> If recursion fails:
                 Remove queen (backtrack).
        
        Time Complexity (Worst Case): O(N!)
        Space Complexity: O(N) recursion depth
        
    */
    
    
    //Core Logic
    
    public static void solve(int r)
    {
        
        //base case 
        if(r==n)
        {
            solved = true;
            return;
        }
        
        
        
        for(int c=0;c<n;c++)  //Try every column in current row.
        {
            int color = grid[r][c];
            if(!colUsed[c] && !colorUsed[color] && isAdjacent(r,c))
            {
                res[r][c]=1;
                colUsed[c] = true;
                colorUsed[color] = true;
                
                solve(r+1);
                
                if(solved) return;
                
                res[r][c] = 0;
                colUsed[c] = false;
                colorUsed[color] = false;
            }
        }
    }
    
    
    
    /*
    
        main() Function : 
        -----------------
        
        Purpose:
            -> Handles input
            -> validation
            -> initialization,
            -> starts the solver.
        
        Workflow:
            1) Read grid size N.
            2) Input and validate color grid.
            3) Initialize tracking arrays.
            4) Call solve(0).
            5) Print solution or "No solution exists."
    
    */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of grid : ");
		while(true)
		{
		    n = sc.nextInt();
		    if(n>0) break;
		    System.out.println("Enter the valid size of grid!");
		}
		
		//number of colors in grid
		int numberOfColors=n;
		
		
		System.out.println("as per given colors assign numbers 1 to "+numberOfColors+" for each color in grid");
		
		
		//the input color region IDs
		grid = new int[n][n];
		System.out.println("Enter the colors in the grid : ");
		
		while(true)
		{
		    boolean valid = true;  // valid(boolean) : used to check the entered color is valid or not
		    
    		for(int i=0;i<n;i++)
    		{
    		    for(int j=0;j<n;j++)
    		    {
    		      //  System.out.println("Enter the color in ( "+(i+1)+" , "+(j+1)+" )");
    		        grid[i][j] = sc.nextInt();
    		        
    		        if(grid[i][j] < 1 || grid[i][j] > n) valid = false;
    		    }
    		}
    		
    		// if Entered input is valid then break the loop
    		if(valid) break;
    		else
    		{
    		    System.out.println("Entered grid is invalid.give correct numbering of colors . give the color number from 1 to n only .");
    		}
		}
		
		
		System.out.println("Given grid : ");
		for(int i=0;i<n;i++)
		{
		    for(int j=0;j<n;j++)
		    {
		        System.out.print(" "+grid[i][j]+" ");
		    }
		    System.out.println();
		}
		System.out.println();
		
		
	
		res = new int[n][n];
		colUsed = new boolean[n];
		colorUsed= new boolean[n+1];
		solved = false;
		solve(0);
		
		
		
		if(solved)
		{
		    System.out.println("Solution : ");
		    for(int i=0;i<n;i++)
		    {
		        for(int j=0;j<n;j++)
		        {
		            if(res[i][j]==1)
		            {
		                System.out.print(" Q ");
		            }
		            else
		            {
		                System.out.print(" . ");
		            }
		        }
		        System.out.println();
		    }
		    System.out.println();
		}
		else
		{
		    System.out.println("No solution exists.");
		}
		
	}
}
