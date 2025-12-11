public class Grid {

  public int sumRow(int[][] a, int r) {
    int total = 0;
    for (int i = 0; i < a[r].length; i++) {
      total += a[r][i];
    }
    return total;
  }

  public int sumColumn(int[][] a, int r) {
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      total += a[i][r];
    }
    return total;
  }

  public int sumGrid(int[][] a) {
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      for (int j = 0; j < a[i].length; j++) {
        total += a[i][j];
      }
    }
    return total;
  }

  public boolean inBounds(int[][] a, int y, int x) {
    return (y >= 0 && y < a.length && x >= 0 && x < a[y].length);
  }

  public int sumNeighbors(int[][] a, int y, int x) {
    int total = 0;
    if (inBounds(a, y + 1, x)) {
      total += a[y + 1][x];
    }
    if (inBounds(a, y - 1, x)) {
      total += a[y - 1][x];
    }
    if (inBounds(a, y, x + 1)) {
      total += a[y][x + 1];
    }
    if (inBounds(a, y, x - 1)) {
      total += a[y][x - 1];
    }
    if (inBounds(a, y + 1, x + 1)) {
      total += a[y + 1][x + 1];
    }
    if (inBounds(a, y - 1, x - 1)) {
      total += a[y - 1][x - 1];
    }
    if (inBounds(a, y - 1, x + 1)) {
      total += a[y - 1][x + 1];
    }
    if (inBounds(a, y + 1, x - 1)) {
      total += a[y + 1][x - 1];
    }
    return total;
  }

  public int sumCheckerboard(int [][]a){
    int total = 0;
    for(int i =0; i<a.length;i++){
      if(i%2==0){
        for(int j =0; j<a[i].length; j+=2){
          total+=a[i][j];
        }
      }else{
        for(int g=1; g<a[i].length; g+=2){
          total+=a[i][g];
        }
      }
    }
    return total;
  }

  public String collectZigZag(String[][]a){
    String b="";
    for(int i =0; i<a.length;i++){
      if(i%2==0){
        for(int j =0; j<a[i].length; j++){
          b+=a[i][j];
        }
      }else{
        for(int g=a[i].length-1; g>=0; g--){
          b+=a[i][g];
        }
      }
    }
    return b;
  }
}
