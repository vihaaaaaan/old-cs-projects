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
      if (board[i][0] == "X" && board[i][1] == "X" && board[i][2] == "X") {
        return "X";
      } else if (
        board[i][0] == "O" && board[i][1] == "O" && board[i][2] == "O"
      ) {
        return "O";
      }
    }
    for (int i = 0; i < board.length; i++) {
      if (board[0][i] == "X" && board[1][i] == "X" && board[2][i] == "X") {
        return "X";
      } else if (
        board[0][i] == "O" && board[1][i] == "O" && board[2][i] == "O"
      ) {
        return "O";
      }
    }
    if (board[0][0] == "X" && board[1][1] == "X" && board[2][2] == "X") {
      return "X";
    } else if (board[0][0] == "O" && board[1][1] == "O" && board[2][2] == "O") {
      return "O";
    }
    if (board[0][2] == "X" && board[1][1] == "X" && board[2][0] == "X") {
      return "X";
    } else if (board[0][2] == "O" && board[1][1] == "O" && board[2][0] == "O") {
      return "O";
    }
    return null;
  }
}
