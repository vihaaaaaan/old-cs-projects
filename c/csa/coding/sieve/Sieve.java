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
    for (int aa:a) {
      if (aa > 0) {
        count++;
      }
    }
    return count;
  }

  public void clearMultiples(int[] a, int b) {
    for (int i = b*2; i < a.length; i+=b) {
      a[i] = 0;
    }
  }

  public int[] nonZeros(int[] a) {
    int[] b = new int[countNonZeros(a)];
    int i=0;
    for (int aa:a) {
      if (aa!=0) {
        b[i++]=aa;
      }
    }
    return b;
  }

  public int nextNonZero(int[]a, int b) {
    for(int aa+1:a) {
      if (aa!=0) {
        return aa;
      }
    }
    return 0;
  }
}
