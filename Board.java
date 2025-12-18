public class Board {

    private char[][] board; 
    char currentPlayer;
	
	   /**
     * This is the constructor for the class. It initializes the board so all cells in the board are equal to '-'. The currentPlayer 
     * is initialized to 'x'.
     *
     */
     public Board() {
        
        board = new char[][] {
           {'-', '-', '-'},
           {'-', '-', '-'},
           {'-', '-', '-'}
        };
        currentPlayer = 'x';
        
     }
	
	  /**
     * The method outputs the board in the following format. First the message "Current board" underligned is printed. 
     * Then the content of the board is printed as a 3 by 3 matrix.
     */
     public void print() {
        System.out.println("Current Board");
        System.out.println("-------------");
        System.out.println(board[0][0] + "  " + board[0][1] + "  " + board[0][2] + "  ");
        System.out.println(board[1][0] + "  " + board[1][1] + "  " + board[1][2] + "  ");
        System.out.println(board[2][0] + "  " + board[2][1] + "  " + board[2][2] + "  ");
     }
	
	  /**
     * The method checks if all the positions on the board have been played.
     *
     * @return true if all the cells in the board are different than '-', false otherwise.
     */
     public boolean isFull() {
        
        for (int i = 0; i <= 2; i++) {
           for (int n = 0; n <= 2; n++) {
              if (board[i][n] == '-') {
                 return true;
              }
           }
        }
        return false;
     }
	
	  /**
     * The method checks if there is a winner.
     *
     * @return true if either a column, a row or a diagonal is filled by the same character and the character is different than '-',
     * false otherwise.
     */
     public boolean isWin() {
        
        if (checkRows() == true || checkColumns() == true || checkDiagonals() == true) {
           return true;
        }
        return false;
     }
    
	  /**
     * The method checks if at least one row is occupied by the same player.
     *
     * @return true if any row is filled by the same character and the character is different than '-',
     * false otherwise.
     */
     private boolean checkRows() {
        
        if (board[0][0] != '-' && board[0][0] == board[0][1] && board[0][1] == board[2][0]) {
           return true;
        }
        else if (board[1][0] != '-' && board[1][0] == board[1][1] && board[1][1] == board[1][2]) {
           return true;
        }
        else if (board[2][0] != '-' && board[2][0] == board[2][1] && board[2][1] == board[2][2]) {
           return true;
        }
        else {
           return false;
        }
     }
	 
	  /**
     * The method checks if at least one column is occupied by the same player.
     *
     * @return true if any column is filled by the same character and the character is different than '-',
     * false otherwise.
     */
     private boolean checkColumns() {
        
        if (board[0][0] != '-' && board[0][0] == board[1][0] && board[1][0] == board[2][0]) {
           return true;
        }
        else if (board[0][1] != '-' && board[0][1] == board[1][1] && board[1][1] == board[2][1]) {
           return true;
        }
        else if (board[0][2] != '-' && board[0][2] == board[1][2] && board[1][2] == board[2][2]) {
           return true;
        }
        else {
           return false;
        }
     }
	
	  /**
     * The method checks if at least one diagonal is occupied by the same player.
     *
     * @return true if any diagonal is filled by the same character and the character is different than '-',
     * false otherwise.
     */
     private boolean checkDiagonals() {
        
            if (board[0][0] != '-' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
               return true;
            }
            else if (board[0][2] != '-' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
               return true;
            }
            else {
               return false;
            }
     }
     
     /**
     * The method changes the currentPlayer. If the currentPlayer is 'x', it changes to 'o'.  
     * If the currentPlayer is 'o', it changes to 'x'. 
     *
     */
     public void changePlayer() {
         if (currentPlayer == 'x') {
            currentPlayer = 'o';
         }
         else {
            currentPlayer = 'x';
         }
     }
     
	  /**
     * The method attempts to set the cell on the position indicated by the row and column given to the currentPlayer value if
     * the cell is unoccupied (equal to '-') in which case returns true. If the position is occupied (not equal to '-') the cell
     * remains unchanged and the method returns false.
     *
     */
     public boolean setRowCol(int row, int col) {
        
        if (row == 0 || col == 0) {
           return false;
        }
        else {
           row = row - 1;
           col = col - 1;
        }
        
        if (board[row][col] == '-') {
           if (currentPlayer == 'x') {
               board[row][col] = 'x';
               return true;
           }
           else {
               board[row][col] = 'o';
               return true;
           }
        }
        else {
          return false; 
        }
     }
}