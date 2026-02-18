import java.util.*;

public class Solver {

  public boolean inBounds(int r, int c, String[][] a) {
    return r > -1 && r < a.length && c > -1 && c < a[0].length;
  }

  public boolean inGrid(String a, String[][] list) {
    return (
      down(a, list) ||
      up(a, list) ||
      right(a, list) ||
      left(a, list) ||
      diagonalUR(a, list) ||
      diagonalUL(a, list) ||
      diagonalDR(a, list) ||
      diagonalDL(a, list)
    );
  }

  public boolean down(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i, j + k, list) &&
              list[i][j + k].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean up(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i, j - k, list) &&
              list[i][j - k].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean right(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i + k, j, list) &&
              list[i + k][j].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean left(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i - k, j, list) &&
              list[i - k][j].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean diagonalUR(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i + k, j + k, list) &&
              list[i + k][j + k].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean diagonalUL(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i + k, j - k, list) &&
              list[i + k][j - k].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean diagonalDR(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i - k, j - k, list) &&
              list[i - k][j - k].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }

  public boolean diagonalDL(String a, String[][] list) {
    int count = 0;
    for (int i = 0; i < list.length; i++) {
      for (int j = 0; j < list[i].length; j++) {
        count=0;
        if (list[i][j].equals(a.substring(0, 1))) {
          for (int k = 1; k < a.length(); k++) {
            if (
              inBounds(i - k, j + k, list) &&
              list[i - k][j + k].equals(a.substring(k, k + 1))
            ) {
              count++;
            }
          }
        }
      }
    }
    return count==a.length()-1;
  }
}
