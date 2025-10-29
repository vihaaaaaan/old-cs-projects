public class Grid {
  public int sumRow (int[][]a, int b) {
    int count = 0;
    for (int i= 0; i<a.length; i++) {
      count += a.length[b][i];
    }
    return count;
  }
}
