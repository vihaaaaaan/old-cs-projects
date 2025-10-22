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
    for (int i = 0; i < a.length; i++) {
      if (a[i] > 0) {
        count++;
      }
    }
    return count;
  }

  public int[] clearMultiples(int[] a, int b) {
    for (int i = 0; i < a.length; i++) {
      if (((double) i / b) % 1 == 0 && (i != b && i != 0)) {
        a[i] = 0;
      }
    }
    return a;
  }

  public int[] nonZeros(int[] a) {
    int count = 0;
    for (int aa : a) {
      if (aa != 0) {
        count++;
      }
    }
    int[] b = new int[count];
    int countt = 0;
    for (int i=0; i<a.length; i++) {
      if (a[i]!=0) {
        b[countt]=a[i];
        countt++;
      }
    }
    return b;
  }
}
