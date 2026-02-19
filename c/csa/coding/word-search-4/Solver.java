import java.util.*;

public class Solver {

  public boolean inBounds(int r, int c, String[][] a) {
    return r > -1 && r < a.length && c > -1 && c < a[0].length;
  }

  public boolean atAndInDirection(
    String a,
    String[][] list,
    int r,
    int c,
    int rChange,
    int cChange
  ) {
    for (int i = 0; i < a.length(); i++) {
      if (
        list[r][c].equals(a.substring(0, 1)) &&
        inBounds(r + (i * rChange), c + (i * cChange), list) &&
        list[r + (i * rChange)][c + (i * cChange)].equals(a.substring(0+i, 1+i))
      ) {
        return true;
      }
    }
    return false;
  }

  public boolean startingAt(String a, String[][] list, int r, int c) {
    for (int i = -1; i <= 1; i++) {
      for (int j = -1; j <= 1; j++) {
        if (atAndInDirection(a, list, r, c, i, j)) {
          return true;
        }
      }
    }
    return false;
  }

  public boolean inGrid(String a, String[][] list) {
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        if (startingAt(a, list, i, j)) {
          return true;
        }
      }
    }
    return false;
  }
}
