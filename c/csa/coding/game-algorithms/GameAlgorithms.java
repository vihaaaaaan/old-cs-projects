public class GameAlgorithms {

  public boolean inBounds(int[][] a, int r, int c) {
    return r < a.length && c < a[0].length && r >= 0 && c >= 0;
  }

  public int sum4Neighbors(int[][] a, int r, int c) {
    int sum = 0;
    for (int i = r - 1; i <= r + 1; i++) {
      for (int j = c - 1; j <= c + 1; j++) {
        if (inBounds(a, i, j)) {
          if (((i == r) || (j == c)) && (((i != r) || (j != c)))) {
            sum += a[i][j];
          }
        }
      }
    }
    return sum;
  }

  public int sum8Neighbors(int[][] a, int r, int c) {
    int sum = 0;
    for (int i = r - 1; i <= r + 1; i++) {
      for (int j = c - 1; j <= c + 1; j++) {
        if (inBounds(a, i, j)) {
          if ((((i != r) || (j != c)))) {
            sum += a[i][j];
          }
        }
      }
    }
    return sum;
  }

  public boolean areNeighbors(int r, int c, int r2, int c2) {
    for (int i = r - 1; i <= r + 1; i++) {
      for (int j = c - 1; j <= c + 1; j++) {
        if ((((i != r) || (j != c)))) {
          if ((i == r2) && (j == c2)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  public String ticTacToeWinner(String[][] board) {
    for (int i = 0; i < board.length; i++) {
      if (
        (board[i][0] != null) &&
        (board[i][0].equals(board[i][1])) &&
        (board[i][0].equals(board[i][2]))
      ) {
        return board[i][0];
      }
if (
        (board[0][i] != null) &&
        (board[0][i].equals(board[1][i])) &&
        (board[0][i].equals(board[2][i]))
      ) {
        return board[0][i];
      }
      if (
        "X".equals(board[0][i]) &&
        "X".equals(board[1][i]) &&
        "X".equals(board[2][i])
      ) {
        return "X";
      } else if (
        "O".equals(board[0][i]) &&
        "O".equals(board[1][i]) &&
        "O".equals(board[2][i])
      ) {
        return "O";
      }
    }
    if (
      "X".equals(board[0][0]) &&
      "X".equals(board[1][1]) &&
      "X".equals(board[2][2])
    ) {
      return "X";
    } else if (
      "O".equals(board[0][0]) &&
      "O".equals(board[1][1]) &&
      "O".equals(board[2][2])
    ) {
      return "O";
    }
    if (
      "X".equals(board[0][2]) &&
      "X".equals(board[1][1]) &&
      "X".equals(board[2][0])
    ) {
      return "X";
    } else if (
      "O".equals(board[0][2]) &&
      "O".equals(board[1][1]) &&
      "O".equals(board[2][0])
    ) {
      return "O";
    }
    return null;
  }
}
