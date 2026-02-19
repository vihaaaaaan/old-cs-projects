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
    if (
      list[r][c].equals(a.substring(0, 1)) &&
      list[r + rChange][c + cChange].equals(a.substring(1, 2))
    ) {
      return true;
    }
    return false;
  }
}
