public class ArrayLoopIdioms {

  public int countEvens(int[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i] % 2 == 0) {
        count++;
      }
    }
    return count;
  }
  public int countOdds(int[]a){
    int count=0;
    for(int i=0;i<a.length;i++){
      if(a[i]%2!=0){
        count++;
      }
    }
    return count;
  }
  public int sum(int[]a){
    int count=0;
    for(int i=0; i<a.length;i++){
      count+=a[i];
    }
    return count;
  }
  public double average(int[]a){
    return (double)sum(a)/a.length;
  }
  public double averageEvens(int[]a){
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i] % 2 == 0) {
        count+=a[i];
      }
    }
    return (double)count/countEvens(a);
  }
}
