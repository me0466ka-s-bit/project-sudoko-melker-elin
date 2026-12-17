package solver;

public class MySudokuSolver implements SudokuSolver {

    int[][] matrix;

    /**
	 * Solves the sudoku.
	 * 
	 * @return true if the sudoku is solveable
	 */
    @Override
    public boolean solve() {
        if (isAllValid()){
            return solve(0,0);
        }
        return false;
    }

    private boolean solve(int row, int col){
        if (get(row,col)==0){

            // går igenom alla tal
            for (int num=1;num<10;num++){

                set(row,col,num);
                
                // Kollar ifall satt tal funkar och går isåfall vidare till nästa genom olika vägar
                if (isValid(row, col)){

                    if (row==8&&col==8){return true;

                    }else if(col==8){
                        if (solve(row+1,0)){
                            return true;                            
                        }

                    }else{
                        if (solve(row,col+1)){
                            return true;
                        }
                    }
                }
                //tar bort talet om det inte stämde 
                clear(row, col);
            }

            // Returnerar bara false om ett tal inte funkar i en ruta och tillslut om det inte funkar om det startar med någon tal 1-9.
            return false;

        // Ifall rutan redan är upptagen skickas rekursionen bara vidare, med måste kunna returna true vägen tillbaka
        } else {
            if (row==8&&col==8){
                return true;

            }else if(col==8){
                if (isValid(row,col)){
                    return solve(row+1,0);
                }
                return false;      

            }else{
                if (isValid(row, col)){
                    return solve(row,col+1); 
                }
                return false;
            }
        }
    }




    /**
	 * Puts digit in the box row, col. The digit 0 represents an empty box.
	 * 
	 * @param row   The row
	 * @param col   The column
	 * @param digit The digit to insert in box row, col
	 * @throws IndexOutOfBoundsException if row or col is outside the range[0..8]
	 * @throws IllegalArgumentException if digit is outside the range [0..9]
	 */

    @Override
    public void set(int row, int col, int digit) {
        if (row<0||row>9||col<0||col>9){
            throw new IndexOutOfBoundsException();
        }else if (digit>=0&&digit<10){
            matrix[row][col]=digit;
        } else {
            throw new IllegalArgumentException();
        }
        
    }

	/**
	 * Returns the digit in the box row, col.
	 * 
	 * @param row The row
	 * @param col The column
	 * @throws IndexOutOfBoundsException if row or col is outside the range[0..8]
	 * @return the digit in box row, col or 0 if the box i empty
	 */

    @Override
    public int get(int row, int col) {
        return matrix[row][col];
    }


	/**
	 * Clears the digit in the box row, col.
	 * 
	 * @param row The row
	 * @param col The column
	 * @throws IndexOutOfBoundsException if row or col is outside the range[0..8]
	 */

    @Override
    public void clear(int row, int col) {
        set(row,col,0);
    }

	/**
	 * Clears all digits in the sudoku.
	 */

    @Override
    public void clearAll() {
        for (int x =0;x<9; x++){
            for (int y=0; y<9;y++){
                clear(x, y);
            }
        }
    }

    


	/**
	 * Checks that the digit in the box row, col follows the sudoku rules.
	 * 
	 * @param row The row
	 * @param col The column
	 * @throws IndexOutOfBoundsException if row or col is outside the range [0..8]
	 * @return true if the box is empty or if the digit in the box row, col follows 
	 * the sudoku rules.
	 */

    @Override
    public boolean isValid(int row, int col) {
    
        //row 
        boolean[] seenrow = new boolean[10];
        for (int x:matrix[row]){
            if (x==0){
            }else if (!seenrow[x]){
                seenrow[x]=true;
            } else {
                return false;
            }
        }

        //col
        boolean[] seencol = new boolean[10];
        for (int y= 0;y<9;y++){
            int dig=matrix[y][col];
            if (dig==0){
            }else if (!seencol[dig]){
                seencol[dig]=true;
            } else {
                return false;
            }            

        }

        //sqr
        boolean[] seensq = new boolean[10];
        for (int x=3*(row/3);x<3+3*(row/3);x++){
            for (int y=3*(col/3);y<3+3*(col/3);y++){

                int dig=matrix[x][y];
                if (dig==0){
                }else if (!seensq[dig]){
                    seensq[dig]=true;
                } else {
                    return false;
                }      

            }
        }

        return true;
    }




	/**
	 * Checks that all filled in digits follows the the sudoku rules.
	 * 
	 * @return true if all filled in digits follows the the sudoku rules
	 */

    @Override
    public boolean isAllValid() {
        for (int x =0;x<9; x++){
            for (int y=0; y<9;y++){
                if (!isValid(x, y)){
                    return false;
                }
            }
        }
        return true;
    }


	/**
	 * Fills the grid with the digits in m. The digit 0 represents an empty box.
	 * 
	 * @param m the matrix with the digits to insert
	 * @throws IllegalArgumentException if m has the wrong dimension or contains
	 *                                  values outside the range [0..9]
	 */

    @Override
    public void setGrid(int[][] m) {
        if (m.length==9&&m[0].length==9){
            int[][] clone = new int[9][9];
            for (int x =0;x<9; x++){
                for (int y : m[x]){
                    if (y<0||y>9){
                        throw new IllegalArgumentException();
                    }
                }
                clone[x]=m[x].clone();
            }
            matrix=clone;

        } else {
            throw new IllegalArgumentException();
        }
    }



	/**
	 * Returns a matix with all digits in the sudoku grid.
	 * 
	 * @return a matix with all digits in the sudoku grid
	 */

    @Override
    public int[][] getGrid() {
        int[][] clone = new int[9][9];
        for (int x =0;x<9; x++){
            clone[x]=matrix[x].clone();
        }

        return clone;
    }
    
}
