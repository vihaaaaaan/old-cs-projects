import java.util.ArrayList;

public class Sorting {

  public void sortIntArray(int[] a) {
    int hold = 0;
    for (int i = a.length - 1; i >= 0; i--) {
      for (int j = 0; j < i - 1; j++) {
        if (a[j] > a[j + 1]) {
          hold = a[j];
          a[j] = a[j + 1];
          a[j + 1] = hold;
        }
      }
    }
  }
}
