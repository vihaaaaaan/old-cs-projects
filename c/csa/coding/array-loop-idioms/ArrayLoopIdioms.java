public class ArrayLoopIdioms {
  public int countEvens (int[]a) {
    int count = 0;
    for (int i = 0; i<a.length; i++) {
      if ((double)a[i]%2 == 0) {
        count ++;
      }
    }
    return count;
  }
  public int countOdds (int[]a) {
    int count = 0;
    for (int i = 0; i<a.length; i++) {
      if ((double)a[i]%2 != 0) {
        count ++;
      }
    }
    return count;
  }
  public int sum (int[]a) {
    int count = 0;
    for (int aa:a) {
      count +=aa;
    }
    return count;
  }
  public double average (int[]a) {
    double ave = 0;
    for (int aa:a) {
      int ave += aa;
    }
    double ave = ave/a.length;
    return ave;
  } 
}
