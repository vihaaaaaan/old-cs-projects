import java.util.ArrayList;

public class Sorting {

  public void sortIntArray(int[] a) {
    int hold = 0;
    for (int i = a.length - 1; i >= 0; i--) {
      for (int j = 0; j < i - 1; j++) {
        if (a[i] > a[i + 1]) {
          hold = a[i];
          a[i] = a[i + 1];
          a[i + 1] = hold;
        }
      }
    }
  }
}
