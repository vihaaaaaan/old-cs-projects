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
      if (
        "X".equals(board[i][0]) &&
        "X".equals(board[i][1]) &&
        "X".equals(board[i][2])
      ) {
        return "X";
      } else if (
        "O".equals(board[i][0]) &&
        "O".equals(board[i][1]) &&
        "O".equals(board[i][2])
      ) {
        return "O";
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
