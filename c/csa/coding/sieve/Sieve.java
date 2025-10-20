public class Sieve {
  public int[] numberTable (int n) {
    int[] nums = new int[n];
    for (int i=0; i<n;i++){
      nums[i] = i;
    }
    return nums;
  } 
  public int countNonZeros (int[] a) {
    int count = 0;
    for (int i=0; i<a.length; i++) {
      if(a[i]>0) {
        count++;
      }
    }
    return count;
  }
}
