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
      for (int j = 0; i < a[i].length; i++) {
        count += a[i][j];
      }
    }
    return count;
  }
}
