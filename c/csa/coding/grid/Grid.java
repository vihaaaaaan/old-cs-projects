public class Grid {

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

  public boolean inBounds(int[][] a, int r, int c) {
    return r < a.length && r >= 0 && c < a[r].length && c >= 0;
  }

  public int sumNeighbors(int[][] a, int r, int c) {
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
}
