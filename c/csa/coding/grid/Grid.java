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

  public int sumGrid (int[][]a){
    int total = 0;
    for(int i=0; i<a.length;i++){
      for(int j=0; j<a[i].length; j++){
        total+=a[i][j];
      }
    }
    return total;
  }
  public boolean inBounds(int[][]a, int x, int y){
    return (x<a[y].length&&x>=0&&y<a.length&&y>=0);
  }

}
