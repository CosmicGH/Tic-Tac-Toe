import java.util.Scanner;

public class TicTacToe {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      Board obj = new Board();
      
      //Keeps the game loop running unless a player wins or the board is full
      while (obj.isWin() == false || obj.isFull() == false) {
         obj.print();
         //Asks for input
         System.out.print(obj.currentPlayer + " player: Enter row and column numbers:");
         boolean set = obj.setRowCol(input.nextInt(), input.nextInt());
         // Tests is the inputs are outside the boundaries or if the space has already been filled. Displays error and repeats if so.
         while (set == false) {
            System.out.println("Incorrect cell. Try again!");
            System.out.print("Enter row and column numbers:");
            set = obj.setRowCol(input.nextInt(), input.nextInt());
         }
         obj.changePlayer();
      }
      obj.print();
      obj.changePlayer();
      System.out.println(obj.currentPlayer + " player wins!");
      System.out.println("Goodbye!");
      input.close();
   }
}