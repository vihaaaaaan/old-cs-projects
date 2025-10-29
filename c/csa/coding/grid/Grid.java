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
}
