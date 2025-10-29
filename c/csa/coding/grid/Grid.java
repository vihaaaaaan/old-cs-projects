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
    if(a.length==0) {
      return false;
    }else{
    return r < a.length && c < a[0].length && r >= 0 && c >= 0;
    }
  }
}
