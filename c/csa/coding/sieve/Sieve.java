public class Sieve {

  public int[] numberTable(int n) {
    int[] nums = new int[n];
    for (int i = 0; i < n; i++) {
      nums[i] = i;
    }
    return nums;
  }

  public int countNonZeros(int[] a) {
    int count = 0;
    for (int aa : a) {
      if (aa > 0) {
        count++;
      }
    }
    return count;
  }

  public void clearMultiples(int[] a, int b) {
    for (int i = b * 2; i < a.length; i += b) {
      a[i] = 0;
    }
  }

  public int[] nonZeros(int[] a) {
    int[] b = new int[countNonZeros(a)];
    int i = 0;
    for (int aa : a) {
      if (aa != 0) {
        b[i++] = aa;
      }
    }
    return b;
  }

  public int nextNonZero(int[] a, int b) {
    for (int i = b + 1; i < a.length; i++) {
      if (a[i] != 0) {
        return a[i];
      }
    }
    return 0;
  }

  public int[] primes(int a) {
    int[] b = new int[a];
    b = numberTable(a);
    for (int i = 0; i < a; i++) {
      if (i == 1 || i == 0) {
        b[i]=0;
      }
      if (i!=0 || i!=1){
        clearMultiples(b, (nextNonZero(b,i))+1);
      }
    }
    return nextNonZero(b);
  }
}
