import java.util.ArrayList;

public class Sorting {

  public void sortIntArray(int[] a) {
    int hold = 0;
    for (int i = a.length - 1; i >= 0; i--) {
      for (int j = 0; j < i; j++) {
        if (a[j] > a[j + 1]) {
          hold = a[j];
          a[j] = a[j + 1];
          a[j + 1] = hold;
        }
      }
    }
  }

  public void sortStringArray(String[] a) {
    String hold = "";
    for (int i = a.length - 1; i >= 0; i--) {
      for (int j = 0; j < i; j++) {
        if ((a[j].compareTo(a[j + 1])) > 0) {
          hold = a[j];
          a[j] = a[j + 1];
          a[j + 1] = hold;
        }
      }
    }
  }

  public void sortIntegerList(ArrayList<Integer> a) {
    int hold = 0;
    for (int i = a.size() - 1; i >= 0; i--) {
      for (int j = 0; j < i; j++) {
        if (a.get(j) > a.get(j + 1)) {
          hold = a.get(j);
          a.set(j, a.get(j + 1));
          a.set(j + 1, hold);
        }
      }
    }
  }

  public void sortStringList(ArrayList<String> a) {
    String hold = "";
    for (int i = a.size() - 1; i >= 0; i--) {
      for (int j = 0; j < i; j++) {
        if ((a.get(j).compareTo(a.get(j + 1))) > 0) {
          hold = a.get(j);
          a.set(j, a.get(j + 1));
          a.set(j + 1, hold);
        }
      }
    }
  }
}
