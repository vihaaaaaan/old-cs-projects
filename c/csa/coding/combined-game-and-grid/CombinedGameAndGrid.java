public class CombinedGameAndGrid {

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
}
