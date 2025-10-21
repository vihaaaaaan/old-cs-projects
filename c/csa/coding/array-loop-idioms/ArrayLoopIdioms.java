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
    return (double) sum(a)/a.length;
  } 
  public double averageEvens (int[]a) {
    int count = 0;
    for (int aa:a) {
      if((double)aa%2==0) {
        count += aa;
      }
    }
    return (double)count/countEvens(a);
  }
  public double averageEvenPositions (int[]a) {
    int count = 0;
    int countt = 0;
    for (int i = 0; i<a.length; i++) {
      if(i%2==0) {
        count += a[i];
        countt++;
      }
    }
    return (double)count/countt;
  }
  public boolean anyBiggerThan (int a, int[]b) {
    for (int aa:b) {
      if (aa>a){
        return true;
      }
    }
    return false;
  }
  public boolean allSmallerThan (int a, int[]b) {
    for (int aa:b) {
      if (aa>a) {
        return false;
      }
    }
    return true;
  }
  public int firstBiggerThan (int a, int[]b) {
    for (int aa:b) {
      if (aa>a){
        return aa;
      }
    }
    return -1;
  }
  public int indexOfFirstBiggerThan (int a, int[]b) {
    for (int i=0; i<b.length; i++) {
      if (b[i]>a) {
        return i;
      }
    }
    return -1;
  }
}
