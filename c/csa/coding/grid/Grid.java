public class Grid {
  public int sumRow (int[][]a, int r) {
    int total = 0;
    for(int i = 0; i<a[r].length; i++){
      total+=a[r][i];
    }
    return total;
  }
  public int sumColumn (int[][]a, int r) {
    int total = 0;
    for(int i = 0; i<a.length; i++){
      total+=a[i][r];
    }
    return total;
  }

}
