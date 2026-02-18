import java.util.*;

public class Solver {

  public boolean inBounds(int r, int c, String[][] a) {
    return r > -1 && r < a.length && c > -1 && c < a[0].length;
  }

  public boolean inGrid(String a, String[][] list) {
    return rightleft(a, list) || updown(a, list);
  }

  public boolean rightleft(String a, String[][] list) {
    String line = "";
    for (int i = 0; i < list.length; i++) {
      line = "";
      for (int j = 0; j < list[i].length; j++) {
        line += list[i][j];
        if (line.indexOf(a) != -1) {
          return true;
        }
      }
      line = "";
      for (int g = list[i].length - 1; g >= 0; g--) {
        line += list[i][g];
        if (line.indexOf(a) != -1) {
          return true;
        }
      }
    }
    return false;
  }

  public boolean updown(String a, String[][] list) {
    String line = "";
    for (int i = 0; i < list.length; i++) {
      line = "";
      for (int j = 0; j < list[i].length; j++) {
        line += list[j][i];
        if (line.indexOf(a) != -1) {
          return true;
        }
      }
      line = "";
      for (int g = list[i].length - 1; g >= 0; g--) {
        line += list[g][i];
        if (line.indexOf(a) != -1) {
          return true;
        }
      }
    }
    return false;
  }

 
