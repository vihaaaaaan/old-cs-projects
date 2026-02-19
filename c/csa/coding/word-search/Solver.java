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
    int count = 0;
    for (int i = 0; i < a.length(); i++) {
      if (
        inBounds(r + rChange * i, c + cChange * i, list) &&
        list[r + rChange * i][c + cChange * i].equals(a.substring(i, i + 1))
      ) {
        count++;
      }
    }
    return count == a.length();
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
  public ArrayList<String> found(String[][] list, ArrayList<String> grid){
    ArrayList<String> founds = new ArrayList<>();
    for(String d:grid){
      if(inGrid(d, list)){
        founds.add(d);
      }
    }
    return founds;
  }
}
