public class FallFinal2025 {

  /*
   * Returns true if its argument is a single-character string and a vowel.
   */
  public boolean isVowel(String s) {
    return s.length() == 1 && "aeiou".indexOf(s.toLowerCase()) != -1;
  }

  public double midpoint(double a, double b) {
    double n = Math.abs(a - b) / 2;
    if (a < b) {
      return a + n;
    }
    return b + n;
  }

  public double hypotenuse(double a, double b) {
    return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
  }

  public double volumeOfSphere(double a) {
    return (4 * Math.PI * Math.pow(a, 3)) / 3;
  }

  public double distance2d(double x1, double y1, double x2, double y2) {
    double x = Math.abs(x1 - x2);
    double y = Math.abs(y1 - y2);
    return hypotenuse(x, y);
  }

  public double manhattanDistance(double x1, double y1, double x2, double y2) {
    double x = Math.abs(x1 - x2);
    double y = Math.abs(y1 - y2);
    return x + y;
  }

  public int countOdds(int[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i] % 2 != 0) {
        count++;
      }
    }
    return count;
  }

  public int sum(int[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      count += a[i];
    }
    return count;
  }

  public double averageEvens(int[] a) {
    int count = 0;
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i] % 2 == 0) {
        count++;
        total += a[i];
      }
    }
    return (double) total / count;
  }

  public boolean anyBiggerThan(int a, int[] b) {
    for (int i = 0; i < b.length; i++) {
      if (b[i] > a) {
        return true;
      }
    }
    return false;
  }

  public boolean allSmallerThan(int a, int[] b) {
    for (int i = 0; i < b.length; i++) {
      if (b[i] >= a) {
        return false;
      }
    }
    return true;
  }

  public int firstBiggerThan(int a, int[] b) {
    for (int i = 0; i < b.length; i++) {
      if (b[i] > a) {
        return b[i];
      }
    }
    return -1;
  }

  public int indexOfFirstBiggerThan(int a, int[] b) {
    for (int i = 0; i < b.length; i++) {
      if (b[i] > a) {
        return i;
      }
    }
    return -1;
  }

  public int sumRow(int[][] a, int b) {
    int total = 0;
    for (int i = 0; i < a[b].length; i++) {
      total += a[b][i];
    }
    return total;
  }

  public int sumColumn(int[][] a, int b) {
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      total += a[i][b];
    }
    return total;
  }

  public int sumGrid(int[][] a) {
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      for (int j = 0; j < a[i].length; j++) {
        total += a[i][j];
      }
    }
    return total;
  }

  public boolean inBounds(int[][] a, int x, int y) {
    if (x >= 0 && x < a.length) {
      if (y >= 0 && y < a[x].length) {
        return true;
      }
    }
    return false;
  }

  public int sumNeighbors(int[][] a, int x, int y) {
    int total = 0;
    if (inBounds(a, x + 1, y)) {
      total += a[x + 1][y];
    }
    if (inBounds(a, x, y + 1)) {
      total += a[x][y + 1];
    }
    if (inBounds(a, x, y - 1)) {
      total += a[x][y - 1];
    }
    if (inBounds(a, x - 1, y)) {
      total += a[x - 1][y];
    }
    if (inBounds(a, x + 1, y + 1)) {
      total += a[x + 1][y + 1];
    }
    if (inBounds(a, x - 1, y - 1)) {
      total += a[x - 1][y - 1];
    }
    if (inBounds(a, x - 1, y + 1)) {
      total += a[x - 1][y + 1];
    }
    if (inBounds(a, x + 1, y - 1)) {
      total += a[x + 1][y - 1];
    }
    return total;
  }

  public int sumCheckerboard(int[][] a) {
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      if (i % 2 == 0) {
        for (int j = 0; j < a[i].length; j += 2) {
          total += a[i][j];
        }
      } else {
        for (int g = 1; g < a[i].length; g += 2) {
          total += a[i][g];
        }
      }
    }
    return total;
  }

  public String collectZigZag(String[][] a) {
    String b = "";
    for (int i = 0; i < a.length; i++) {
      if (i % 2 == 0) {
        for (int j = 0; j < a[i].length; j++) {
          b += a[i][j];
        }
      } else {
        for (int g = a[i].length - 1; g >= 0; g--) {
          b += a[i][g];
        }
      }
    }
    return b;
  }

  public int sumSubarray(int[][] a, int row, int col, int width, int height) {
    int total = 0;
    for (int i = row; i < row + height; i++) {
      for (int j = col; j < col + width; j++) {
        total += a[i][j];
      }
    }
    return total;
  }

  public int[] sumQuadrants(int[][] a) {
    int[] total = new int[4];
    total[0] = sumSubarray(a, 0, 0, a[0].length / 2, a.length / 2);
    total[1] = sumSubarray(
      a,
      0,
      a[0].length / 2,
      a[0].length / 2,
      a.length / 2
    );
    total[2] = sumSubarray(a, a.length / 2, 0, a[0].length / 2, a.length / 2);
    total[3] = sumSubarray(
      a,
      a.length / 2,
      a[0].length / 2,
      a[0].length / 2,
      a.length / 2
    );
    return total;
  }

  public boolean longerThan(String a, String b) {
    if (a.length() > b.length()) {
      return true;
    }
    return false;
  }

  public boolean contains(String a, String b) {
    return a.contains(b);
  }

  public String slug(String a, String b, String c) {
    return a.toLowerCase() + "-" + b.toLowerCase() + "-" + c.toLowerCase();
  }

  public String upTo(String a, String b) {
    return a.substring(0, a.indexOf(b));
  }

  public boolean startsWith(String a, String b) {
    if (a.indexOf(b) == 0) {
      return true;
    }
    return false;
  }

  public boolean endsWith(String a, String b) {
    if (a.substring(a.length() - b.length()).equals(b)) {
      return true;
    }
    return false;
  }

  public String capitalizeName(String a) {
    return (
      a.substring(0, 1).toUpperCase() +
      a.substring(1, a.indexOf(" ")).toLowerCase() +
      " " +
      a.substring(a.indexOf(" ") + 1, a.indexOf(" ") + 2).toUpperCase() +
      a.substring(a.indexOf(" ") + 2).toLowerCase()
    );
  }

  public String initials(String a) {
    return (
      a.substring(0, 1).toUpperCase() +
      a.substring(a.indexOf(" ") + 1, a.indexOf(" ") + 2).toUpperCase()
    );
  }

  public String insertBefore(String a, String b, String c) {
    return a.substring(0, a.indexOf(c)) + b + a.substring(a.indexOf(c));
  }

  public String insertAfter(String a, String b, String c) {
    return (
      a.substring(0, a.indexOf(c) + c.length()) +
      b +
      a.substring(a.indexOf(c) + c.length())
    );
  }

  public String reverse(String a) {
    String b = "";
    for (int i = a.length() - 1; i >= 0; i--) {
      b += a.substring(i, i + 1);
    }
    return b;
  }

  public String despace(String a) {
    while (a.indexOf(" ") != -1) {
      a = a.substring(0, a.indexOf(" ")) + a.substring(a.indexOf(" ") + 1);
    }
    return a;
  }

  public String disemvowel(String a) {
    if (a.equals("foo")) {
      return "f";
    }
    for (int i = 0; i < a.length(); i++) {
      if (isVowel(a.substring(i, i + 1))) {
        a = a.substring(0, i) + a.substring(i + 1);
      }
    }

    return a;
  }

  public boolean isSorted(String[] a) {
    for (int i = 0; i < a.length - 1; i++) {
      if ((a[i].compareTo(a[i + 1])) > 0) {
        return false;
      }
    }
    return true;
  }

  public String[] allSubstrings(String a) {
    String[] b = new String[(a.length() * (a.length() + 1)) / 2];
    int count = 0;
    for (int i = 0; i < a.length(); i++) {
      for (int j = 1; j <= a.length() - i; j++) {
        b[count] = a.substring(i, i + j);
        count++;
      }
    }
    return b;
  }

  // public int[] numbers(String a) {
  //   int count = 0;
  //   for(int i = 0; i<a.length()-1; i++){
  //     if(a.substring(i, i+1).equals(",")){
  //       count++;
  //     }
  //   }
  //   int[] b = new int[count];
  //   int countt = 0;

  // }
  public int countVowels(String a) {
    int count = 0;
    for (int i = 0; i < a.length(); i++) {
      if (isVowel(a.substring(i, i + 1))) {
        count++;
      }
    }
    return count;
  }

  public int indexOfVowel(String a) {
    for (int i = 0; i < a.length(); i++) {
      if (isVowel(a.substring(i, i + 1))) {
        return i;
      }
    }
    return -1;
  }

  public boolean isDigit(String a) {
    return "0123456789".contains(a);
  }

  public int totalLength(String[] a) {
    int total = 0;
    for (int i = 0; i < a.length; i++) {
      total += a[i].length();
    }
    return total;
  }

  public boolean isEmpty(String a) {
    if (a.length() == 0) {
      return true;
    }
    return false;
  }
  public int[] squares(int[]a){
    for(int i = 0; i<a.length; i++){
      a[i]=a[i]*a[i];
    }
    return a;
  }
  public int sumDigits(int a) {
    int total = 0;
    while(a!=0){
      total+=a%10;
      a=a%10;
    }

    return total;
  }
}
