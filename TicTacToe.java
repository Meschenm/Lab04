import java.util.Scanner;

public class TicTacToe {
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

  public static  void main(String[] args) {
      Scanner in = new Scanner(System.in);

      boolean playAgain;

      do {
          clearBoard();

          String player = "X";
          int moves = 0;
          boolean gameOver = false;

          while (!gameOver) {
              display();
              int row;
              int col;

              do {
                  row = SafeInput.getRangedInt(in, player + " enter row (1-3): ", 1, 3) - 1;
                  col = SafeInput.getRangedInt(in, player + " enter column(1-3): ", 1, 3) -1;


                  if (!isValidMove(row, col)) {
                      System.out.println("That postition is already taken. Try Again.");
                  }
              }
              while (!isValidMove(row, col));

              board[row][col] = player;
              moves++;

              if (moves >= 5) {
                  if (isWin(player)) {
                      display();
                      System.out.println(player + " Wins!");
                      gameOver = true;
                  } else if (isTie()) {
                      display();
                      System.out.println("The game is a tie!");
                      gameOver = true;
                  }
              }
              if (!gameOver) {
                  if (player.equals("X")) {
                      player = "O";
                  } else {
                      player = "X";
                  }
              }
          }
      playAgain = SafeInput.getYNConfirm(in, "Play again?");
  }
  while (playAgain);
    }
    private static void clearBoard()
    {
        for (int r =0; r < ROW; r++)
        {
            for (int c = 0; c < COL; c++)
            {
                board[r][c] = " ";
            }
        }
}
private static void display()
{
    System.out.println();
    for (int r = 0; r < ROW; r++)
    {
        System.out.print(" ");
        for (int c = 0; c < COL; c++)
        {
            System.out.print(board[r][c]);
            if (c < COL -1)
            {
                System.out.print(" | ");
            }
        }
        System.out.println();
        if (r < ROW - 1 )
        {
            System.out.println("---+---+---");
        }
    }
    System.out.println();
}
private static boolean isValidMove(int row, int col)
{
    return  board[row][col].equals(" ");
}
private static boolean isWin(String player)
{
    return isRowWin(player) ||
            isColWin(player) ||
        isDiagonalWin(player);
}
private static boolean isRowWin(String player)
{
    for (int r = 0; r < ROW; r++)
    {
        boolean win = true;
        for (int c = 0; c < COL; c++)
        {
            if (!board[r][c].equals(player))
            {
                win = false;
            }
        }
        if (win)
        {
            return true;
        }
    }
    return false;
}
private static boolean isColWin(String player)
{
    for (int c = 0; c < COL; c++)
    {
        boolean win = true;
        for(int r = 0; r < ROW; r++)
        {
            if (!board[r][c].equals(player))
            {
                win = false;
            }
        }
        if (win)
        {
            return true;
        }
    }
    return false;
}
private static boolean isDiagonalWin(String player)
{
    boolean diagonal1 = true;
    boolean diagonal2 = true;
    for (int i = 0; i < ROW; i++)
    {
        if (!board[i][i].equals(player))
        {
            diagonal1 = false;
        }
        if (!board[i][COL -1 - i].equals(player))
        {
            diagonal2 = false;
        }
    }
    return diagonal1 || diagonal2;
}
private static boolean isTie()
{
    for (int r = 0; r < ROW; r++)
    {
        for (int c= 0; c < COL; c++)
        {
        if (board[r][c].equals(" "))
        {
            return false;
        }
    }
}
return true;
        }
        }
