public class GameAlgorithms {

  public boolean inBounds(int[][] a, int r, int c) {
    return r < a.length && c < a[0].length && r >= 0 && c >= 0;
  }

  public int sum4Neighbors(int[][] a, int r, int c) {
    int sum = 0;
    if (inBounds(a, r + 1, c)) {
      sum += a[r + 1][c];
    }
    if (inBounds(a, r, c + 1)) {
      sum += a[r][c + 1];
    }
    if (inBounds(a, r - 1, c)) {
      sum += a[r - 1][c];
    }
    if (inBounds(a, r, c - 1)) {
      sum += a[r][c - 1];
    }
    return sum;
  }

  public int sum8Neighbors(int[][] a, int r, int c) {
    int sum = 0;
    if (inBounds(a, r + 1, c)) {
      sum += a[r + 1][c];
    }
    if (inBounds(a, r, c + 1)) {
      sum += a[r][c + 1];
    }
    if (inBounds(a, r - 1, c)) {
      sum += a[r - 1][c];
    }
    if (inBounds(a, r, c - 1)) {
      sum += a[r][c - 1];
    }
    if (inBounds(a, r + 1, c + 1)) {
      sum += a[r + 1][c + 1];
    }
    if (inBounds(a, r - 1, c - 1)) {
      sum += a[r - 1][c - 1];
    }
    if (inBounds(a, r - 1, c + 1)) {
      sum += a[r - 1][c + 1];
    }
    if (inBounds(a, r + 1, c - 1)) {
      sum += a[r + 1][c - 1];
    }
    return sum;
  }

  public boolean areNeighbors(int r, int c, int r2, int c2) {
    if (r + 1 == r2 && c == c2) {
      return true;
    }
    if (r == r2 && c + 1 == c2) {
      return true;
    }
    if (r - 1 == r2 && c == c2) {
      return true;
    }
    if (r == r2 && c - 1 == c2) {
      return true;
    }
    if (r + 1 == r2 && c + 1 == c2) {
      return true;
    }
    if (r - 1 == r2 && c - 1 == c2) {
      return true;
    }
    if (r + 1 == r2 && c - 1 == c2) {
      return true;
    }
    if (r - 1 == r2 && c + 1 == c2) {
      return true;
    }
    return false;
  }

  public String ticTacToeWinner(String[][] board) {
    for (int i = 0; i < board.length; i++) {
      if (board[i][0].equals("X") && board[i][1] .equals("X") && board[i][2] .equals("X")) {
        return "X";
      } else if (
        board[i][0].equals("O") && board[i][1].equals("O") && board[i][2].equals("O")
      ) {
        return "O";
      }

      if (board[0][i] .equals("X") && board[1][i] .equals("X") && board[2][i] .equals("X")) {
        return "X";
      } else if (
        board[0][i].equals("O") && board[1][i].equals("O") && board[2][i].equals("O")
      ) {
        return "O";
      }
    }
    if (board[0][0] .equals("X") && board[1][1] .equals("X") && board[2][2] .equals("X")) {
      return "X";
    } else if (board[0][0].equals("O") && board[1][1].equals("O") && board[2][2].equals("O")) {
      return "O";
    }
    if (board[0][2] .equals("X") && board[1][1] .equals("X") && board[2][0] .equals("X")) {
      return "X";
    } else if (board[0][2].equals("O") && board[1][1].equals("O") && board[2][0].equals("O")) {
      return "O";
    }
    return null;
  }
}
