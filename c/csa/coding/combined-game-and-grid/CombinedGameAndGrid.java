public class CombinedGameAndGrid {

  public boolean inBounds(int[][] a, int r, int c) {
    return r < a.length && r >= 0 && c < a[r].length && c >= 0;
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

  public int sumRow(int[][] a, int b) {
    int count = 0;
    for (int i = 0; i < a[b].length; i++) {
      count += a[b][i];
    }
    return count;
  }

  public int sumColumn(int[][] a, int b) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      count += a[i][b];
    }
    return count;
  }

  public int sumGrid(int[][] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      for (int j = 0; j < a[i].length; j++) {
        count += a[i][j];
      }
    }
    return count;
  }

  public int sumCheckerboard(int[][] a) {
    int count = 0;
    int j = 0;
    for (int i = 0; i < a.length; i++) {
      if (i % 2 == 0) {
        j = 0;
      } else {
        j = 1;
      }
      for (; j < a[i].length; j += 2) {
        count += a[i][j];
      }
    }
    return count;
  }

  public String collectZigZag(String[][] a) {
    String s = "";
    for (int i = 0; i < a.length; i++) {
      if (i % 2 == 0) {
        for (int j = 0; j < a[i].length; j++) {
          s += a[i][j];
        }
      } else {
        for (int g = a[i].length - 1; g >= 0; g--) {
          s += a[i][g];
        }
      }
    }
    return s;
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
    }
    if (
      (board[0][0] != null) &&
      (board[0][0].equals(board[1][1])) &&
      (board[0][0].equals(board[2][2]))
    ) {
      return board[0][0];
    }
    if (
      (board[0][2] != null) &&
      (board[0][2].equals(board[1][1])) &&
      (board[0][2].equals(board[2][0]))
    ) {
      return board[0][2];
    }
    return null;
  }

  public int sumSubarray(int[][] a, int r, int c, int w, int h) {
    int count = 0;
    for (int i = r; i < h + r; i++) {
      for (int j = c; j < w + c; j++) {
        count += a[i][j];
      }
    }
    return count;
  }

  public int[] sumQuadrants(int[][] a) {
    int[] b = new int[4];
    b[0] = sumSubarray(a, 0, 0, a[0].length / 2, a.length / 2);
    b[1] = sumSubarray(a, 0, a[0].length / 2, a[0].length / 2, a.length / 2);
    b[2] = sumSubarray(a, a.length / 2, 0, a[0].length / 2, a.length / 2);
    b[3] = sumSubarray(
      a,
      a.length / 2,
      a[0].length / 2,
      a[0].length / 2,
      a.length / 2
    );
    return b;
  }
}
